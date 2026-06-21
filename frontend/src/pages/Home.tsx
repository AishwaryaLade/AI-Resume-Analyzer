import { useState } from "react";
import Navbar from "../components/Navbar";
import { uploadResume } from "../services/ResumeService";
import type { ResumeResponse } from "../types/Resume";
import ATSScoreCard from "../components/ATSScoreCard";
import SkillCard from "../components/SkillsCard";
import SuggestionCard from "../components/SuggestionCard";
function Home() {

  const [file, setFile] = useState<File | null>(null);
  const [result, setResult] = useState<ResumeResponse | null>(null);
  const [loading, setLoading] = useState(false);

  const handleUpload = async () => {

    if (!file) {
      alert("Please select Resume");
      return;
    }

    try {

      setLoading(true);

      const response = await uploadResume(file);

      setResult(response);

    } catch (e) {

      console.log(e);

      alert("Upload Failed");

    } finally {

      setLoading(false);

    }

  };

  return (
    <>
      <Navbar />

      <div className="container py-5">

        <div className="card shadow-lg border-0 rounded-4">

          <div className="card-body p-5">

            <h1 className="text-center fw-bold text-primary">
              🚀 AI Resume Analyzer
            </h1>

            <p className="text-center text-muted">
              Upload Resume & Check ATS Score
            </p>

            <hr />

            <input
              type="file"
              accept=".pdf"
              className="form-control form-control-lg"
              onChange={(e) => {

                if (e.target.files) {

                  setFile(e.target.files[0]);

                }

              }}
            />

            <button
              className="btn btn-primary w-100 mt-4 btn-lg"
              onClick={handleUpload}
            >

              {loading ? "Analyzing..." : "Analyze Resume"}

            </button>

          </div>

        </div>

       {result && (

<div className="mt-5">

    <ATSScoreCard score={result.atsScore} />

    <div className="row mt-4">

        <div className="col-md-6 mb-4">

            <SkillCard
                title="✅ Skills Found"
                items={result.skills}
                color="text-success"
            />

        </div>

        <div className="col-md-6 mb-4">

            <SkillCard
                title="❌ Missing Skills"
                items={result.missingSkills}
                color="text-danger"
            />

        </div>

    </div>

    <SuggestionCard
        suggestions={result.suggestions}
    />

</div>

)}

      </div>

    </>
  );

}

export default Home;