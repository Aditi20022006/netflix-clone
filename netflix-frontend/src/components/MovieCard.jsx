import { useNavigate } from "react-router-dom";

function MovieCard({ movie, onAdd }) {
    const navigate = useNavigate();
    return (
        <div
            style={{
                width: "250px",
                backgroundColor: "#222",
                borderRadius: "10px",
                overflow: "hidden",
                transition: "0.3s",
                padding: "20px",
            }}
        >
            <div
                style={{
                    height: "300px",
                    backgroundColor: "#444",
                    display: "flex",
                    alignItems: "center",
                    justifyContent: "center",
                    fontSize: "20px",
                    marginBottom: "15px",
                }}
            >
                🎬
            </div>

            <h2
                style={{ cursor: "pointer" }}
                onClick={() => navigate(`/movies/${movie.id}`)}
            >
                {movie.title}
            </h2>

            <button onClick={() => onAdd(movie.id)}>
                Add to Watchlist
            </button>
        </div>
    );
}

export default MovieCard;