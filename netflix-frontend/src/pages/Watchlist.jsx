import { useEffect, useState } from "react";
import api from "../services/api";

function Watchlist() {

    const [watchlist, setWatchlist] = useState([]);

    useEffect(() => {
        fetchWatchlist();
    }, []);

    const fetchWatchlist = async () => {

        try {

            const response = await api.get("/watchlist");

            setWatchlist(response.data);

        } catch (error) {

            console.log(error);

        }

    };
    const deleteMovie = async (id) => {

        try {

            await api.delete(`/watchlist/${id}`);

            fetchWatchlist();

        } catch (error) {

            console.log(error);

        }

    };
    return (
        <div>

            <h1>My Watchlist</h1>

            {watchlist.map((item) => (

                <div key={item.id}>

                    <h3>{item.movie.title}</h3>

                    <button
                        onClick={() => deleteMovie(item.id)}
                    >
                        Remove
                    </button>

                    <hr />

                </div>

            ))}

        </div>
    );
}

export default Watchlist;