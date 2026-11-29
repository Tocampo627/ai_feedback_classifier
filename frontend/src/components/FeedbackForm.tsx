import {useState} from "react";
type ApiError = {
    title?: string;
    detail?: string;
    status?: number;
};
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

            if (!response.ok) {
                const apiError: ApiError = await response.json();

                throw new Error(
                    apiError.detail ?? "Unable to classify feedback."
                );
            }

            const data: { category: string } = await response.json();
            setCategory(data.category);
        } catch (err) {
            if (err instanceof Error) {
                setError(err.message);
            } else {
                setError("Something went wrong. Please try again.");
            }
        } finally {
            setLoading(false);
        }


    }


    return (
        <main className="page">
            <header className="site-header">
                <div className="brand">
                    <span className="brand-icon">✳</span>
                    <span>lush monstera.</span>
                </div>
                <span className="header-label">CUSTOMER EXPERIENCE</span>
            </header>

            <section className="feedback-card">
                <span className="eyebrow">WE VALUE YOUR FEEDBACK</span>

                <h1>How was your experience?</h1>

                <p className="description">
                    Tell us about your recent order.
                    We'd love to hear from you.
                </p>

                <div className="form-field">
                    <label htmlFor="review">Your review</label>

                    <textarea
                        id="review"
                        placeholder="Write your feedback here..."
                        value={message}
                        onChange={(event) => {
                            setMessage(event.target.value);
                            setCategory(null);
                            setError('');
                        }}
                        rows={5}
                    />
                </div>

                <button
                    className="submit-button"
                    type="button"
                    onClick={handleSubmit}
                    disabled={loading || !message.trim()}
                >
                    {loading ? 'Classifying...' : 'Submit review'}
                    {!loading && <span aria-hidden="true">→</span>}
                </button>

                {category && (
                    <div className="result-card" role="status">
                        <div className="result-heading">
                            <span className="check-icon">✓</span>
                            Feedback classified
                        </div>

                        <div className="result-content">
                            <span>Category</span>
                            <span className="category-badge">{category}</span>
                        </div>
                    </div>
                )}

                {error && (
                    <p className="error-message" role="alert">
                        {error}
                    </p>
                )}
            </section>

            <footer className="site-footer">
                Thoughtful feedback. Better experiences.
            </footer>
        </main>
    );
}