type Props = {
  score: number;
};

function ATSScoreCard({ score }: Props) {

  let color = "bg-danger";

  if (score >= 80) color = "bg-success";
  else if (score >= 60) color = "bg-warning";

  return (

    <div className="card shadow border-0">

      <div className="card-body text-center">

        <h3 className="mb-4">
          ATS Score
        </h3>

        <div
          className={`${color} rounded-circle mx-auto d-flex align-items-center justify-content-center`}
          style={{
            width: "170px",
            height: "170px",
            color: "white",
            fontSize: "40px",
            fontWeight: "bold"
          }}
        >

          {score}%

        </div>

      </div>

    </div>

  );

}

export default ATSScoreCard;