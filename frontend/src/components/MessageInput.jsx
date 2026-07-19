import { useEffect, useState, useRef } from "react";

function MessageInput({ onSend, sessionId }) {

    const [message, setMessage] = useState("");

    const [isListening, setIsListening] = useState(false);
    const [recognition, setRecognition] = useState(null);

    // Stores latest sessionId value
    // Needed because speech callbacks keep old values (stale closure problem)
    const sessionRef = useRef(sessionId);
    const onSendRef = useRef(onSend);

    /*
       Whenever session changes,
       update ref with latest value.
    */
    useEffect(() => {
        sessionRef.current = sessionId;
        onSendRef.current = onSend;
    }, [sessionId, onSend]);

    /*
       Create SpeechRecognition object only once
       when component loads.
    */
    useEffect(() => {

        if(!("webkitSpeechRecognition" in window)) {
            console.log("Speech Recognition not supported");
            return;
        }

        // Create speech recognition instance
        const speechRecognition = new window.webkitSpeechRecognition();

        // Stop automatically after one sentence
        speechRecognition.continuous = false;

        // Don't return partial text while speaking
        speechRecognition.interimResults = false;

        // Language used for speech recognition
        speechRecognition.lang = "en-US";

        /*
           Triggered when user finishes speaking
           and browser converts speech to text.
        */
        speechRecognition.onresult = (event) => {

            // Extract spoken text
            const transcript = event.results[0][0].transcript;

            // Show text inside input box
            setMessage(transcript);

            setTimeout(() => {

                console.log("Current session:", sessionRef.current);

                // Send only if session exists
                if (sessionRef.current) {
                    onSendRef.current(transcript);
                }

                setMessage("");
                
            }, 300);
        };

        speechRecognition.onstart = () => {
            setIsListening(true);
        };

        speechRecognition.onend = () => {
            setIsListening(false);
        };

        speechRecognition.onerror = (event) => {

            if(event.error === "not-allowed") {
                alert("Please allow microphone access.");
            }
            setIsListening(false);
        };

        setRecognition(speechRecognition);

    }, []);

    const handleVoiceInput = () => {

        // console.log("MessageInput SessionId:", sessionId);

        if(!recognition) {
            alert("Voice input not supported.");
            return;
        }

        if(isListening) {
            recognition.stop();
        }
        else {
            recognition.start();
        }
    };

    const handleSend = () => {

        if (!message.trim()) {
            alert("Please enter a message before sending.");
            return;
        }

        onSend(message);

        setMessage("");
    };

    return (
        <div
            className="message-input-container"
            style={{
                display: "flex",
                width: "100%",
                gap: "8px",
                alignItems: "center",
                flexWrap: "nowrap"
            }}
        >
            <input
                type="text"
                value={message}
                onChange={(e) => setMessage(e.target.value)}
                onKeyDown={(e) => {
                    if (e.key === "Enter") {
                        handleSend();
                    }
                }}
                placeholder="Ask anything..."
                style={{
                    flex: 1,
                    minWidth: 0,
                    padding: "12px",
                    borderRadius: "10px",
                    border: "1px solid #555",
                    fontSize: "16px",
                    outline: "none"
                }}
            />

            <button
                onClick={handleVoiceInput}
                disabled={!sessionId}
                style={{
                    padding: "10px",
                    minWidth: "45px",
                    borderRadius: "10px",
                    border: "none",
                    background:
                        !sessionId
                            ? "#64748b"
                            : isListening
                                ? "#dc2626"
                                : "#10b981",
                    color: "white",
                    fontSize: "16px",
                    opacity: !sessionId ? 0.7 : 1,
                    cursor: !sessionId ? "not-allowed" : "pointer"
                }}
            >
                {isListening ? "⏹️" : "🎤"}
            </button>

            <button
                onClick={handleSend}
                style={{
                    padding: "10px 14px",
                    borderRadius: "10px",
                    border: "none",
                    background: "#2563eb",
                    color: "white",
                    cursor: "pointer",
                    fontWeight: "bold",
                    whiteSpace: "nowrap",
                }}
            >
                Send
            </button>
        </div>
    );
}

export default MessageInput;