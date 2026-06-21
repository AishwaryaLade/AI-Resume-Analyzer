// import { useState } from "react";
// import axios from "axios";

// function App() {
//   const [file, setFile] = useState<File | null>(null);
//   const [result, setResult] = useState("");
//   const [loading, setLoading] = useState(false);

//   const uploadResume = async () => {
//     if (!file) {
//       alert("Please select a resume.");
//       return;
//     }

//     const formData = new FormData();
//     formData.append("file", file);

//     try {
//       setLoading(true);

//       const response = await axios.post(
//         "http://localhost:8080/api/resume/upload",
//         formData,
//         {
//           headers: {
//             "Content-Type": "multipart/form-data",
//           },
//         }
//       );

//       setResult(response.data);
//     } catch (error) {
//       console.error(error);
//       alert("Upload Failed");
//     } finally {
//       setLoading(false);
//     }
//   };

//   return (
//     <div className="container mt-5">

//       <div className="card shadow p-4">

//         <h2 className="text-center text-primary">
//           AI Resume Analyzer
//         </h2>

//         <hr />

//         <input
//           type="file"
//           className="form-control"
//           accept=".pdf"
//           onChange={(e) => {
//             if (e.target.files)
//               setFile(e.target.files[0]);
//           }}
//         />

//         <button
//           className="btn btn-primary mt-3"
//           onClick={uploadResume}
//         >
//           {loading ? "Analyzing..." : "Analyze Resume"}
//         </button>

//         {result && (
//           <div className="mt-4">

//             <h4>ATS Report</h4>

//             <pre
//               style={{
//                 whiteSpace: "pre-wrap",
//               }}
//             >
//               {result}
//             </pre>

//           </div>
//         )}

//       </div>

//     </div>
//   );
// }

// export default App;
import Home from "./pages/Home";

function App() {
  return <Home />;
}

export default App;