import { FaRobot } from "react-icons/fa";

function Navbar() {
  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-primary shadow">
      <div className="container">

        <span className="navbar-brand fw-bold fs-3">

          <FaRobot className="me-2" />

          AI Resume Analyzer

        </span>

      </div>
    </nav>
  );
}

export default Navbar;