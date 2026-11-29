import {useState} from "react";

export default function FeedbackForm(){
    const [message, setMessage] = useState('');
    const [category, setCategory] = useState<string|null>(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');

    async function handleSubmit(){
        if (!message.trim()) return;

        setLoading(true);
        setCategory(null);
        setError('');
        try{
            const response = await fetch('/api/classify',{
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({message})
            })

            if(!response.ok){
                throw new Error("Unable to classify feedback ")
            }

            const data: { category: string } = await response.json();
            setCategory(data.category);
        } catch {
            setError("Something went wrong please try again");
        } finally {
            setLoading(false);
        }


    }
    return(
        <div>
            <h1>How was your experience?</h1>
            <p>Tell us about your recent order:</p>

            <textarea
                placeholder="Write your feedback here..."
                value={message}
                onChange={(event) => setMessage(event.target.value)}
            />

            <button
                type="button"
                onClick={handleSubmit}
                disabled={loading || !message.trim()}
            >
                {loading ? 'Classifying':'Submit Review'}
            </button>

            {category && (
                <p>
                    Classification: <strong>{category}</strong>
                </p>
            )}

            {error && <p>{error}</p>}


        </div>
    );
}