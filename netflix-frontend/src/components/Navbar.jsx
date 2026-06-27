import { Link } from "react-router-dom";
import { useNavigate } from "react-router-dom";
function Navbar() {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem("token");
        navigate("/login");
    };
    return (
        <nav
            style={{
                display: "flex",
                justifyContent: "space-between",
                alignItems: "center",
                padding: "20px 40px",
                backgroundColor: "#000",
            }}
        >
            <h2 style={{ color: "#E50914" }}>Netflix Clone</h2>
            <div style={{ display: "flex", gap: "20px", alignItems: "center" }}>

                <Link to="/movies">Movies</Link>

                <Link to="/watchlist">Watchlist</Link>

                <button onClick={handleLogout}>
                    Logout
                </button>

            </div>
        </nav>
    );
}

export default Navbar;