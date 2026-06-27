import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import api from "../services/api";
import Navbar from "../components/Navbar";

function MovieDetails() {

    const { id } = useParams();

    const [movie, setMovie] = useState(null);

    useEffect(() => {
        fetchMovie();
    }, []);

    const fetchMovie = async () => {

        try {

            const response = await api.get(`/movies/${id}`);

            setMovie(response.data);

        } catch (error) {

            console.log(error);

        }

    };
    const addToWatchlist = async () => {

    try {

        await api.post("/watchlist", {
            movieId: movie.id
        });

        alert("Movie added to watchlist!");

    } catch (error) {

        console.log(error);
        alert("Could not add movie.");

    }

};

    if (!movie) {
        return <h2>Loading...</h2>;
    }
    console.log(movie);
console.log(movie.posterUrl);

    return (
        <>
            <Navbar />

<div
    style={{
        display: "flex",
        gap: "50px",
        padding: "40px",
        color: "white",
        alignItems: "flex-start"
    }}
>
<img
    src={movie.posterUrl}
    alt={movie.title}
    style={{
        width: "320px",
        borderRadius: "15px",
        boxShadow: "0 0 20px rgba(0,0,0,0.5)"
    }}
/>

<div>

    <h1>{movie.title}</h1>

    <h2>⭐ {movie.rating}</h2>

    <h3>{movie.genre}</h3>

    <h4>{movie.releaseYear}</h4>

    <p>{movie.description}</p>

    <div style={{ marginTop: "30px" }}>

        <button style={{ marginRight: "20px" }}>
            ▶ Play
        </button>

        <button onClick={addToWatchlist}>
            ❤️ Add to Watchlist
        </button>

    </div>

</div>
to Watchlist
</div>
        
        </>
    );
}

export default MovieDetails;