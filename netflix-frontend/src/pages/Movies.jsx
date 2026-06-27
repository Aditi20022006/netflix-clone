import { useEffect, useState } from "react";
import api from "../services/api";
import Navbar from "../components/Navbar";
import MovieCard from "../components/MovieCard";

function Movies() {

    const [movies, setMovies] = useState([]);
    const [search, setSearch] = useState("");

    useEffect(() => {
        fetchMovies();
    }, []);

    const fetchMovies = async () => {
        try {
            const response = await api.get("/movies");
            setMovies(response.data);
        } catch (error) {
            console.log(error);
        }
    };

    const addToWatchlist = async (movieId) => {
        try {
            await api.post("/watchlist", {
                movieId: movieId,
            });

            alert("Movie added to watchlist!");
        } catch (error) {
            console.log(error);
            alert("Could not add movie.");
        }
    };

    return (
        <>
            <Navbar />

            <div style={{ padding: "20px" }}>
                <h1>Movies</h1>

                <input
                    type="text"
                    placeholder="Search movies..."
                    value={search}
                    onChange={(e) => setSearch(e.target.value)}
                    style={{
                        padding: "10px",
                        width: "300px",
                        marginBottom: "20px",
                        fontSize: "16px",
                    }}
                />

                <div
                    style={{
                        display: "flex",
                        flexWrap: "wrap",
                        gap: "20px",
                    }}
                >
                    {movies
                        .filter((movie) =>
                            movie.title
                                .toLowerCase()
                                .includes(search.toLowerCase())
                        )
                        .map((movie) => (
                            <MovieCard
                                key={movie.id}
                                movie={movie}
                                onAdd={addToWatchlist}
                            />
                        ))}
                </div>
            </div>
        </>
    );
}

export default Movies;