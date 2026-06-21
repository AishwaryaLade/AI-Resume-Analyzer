interface Props{
    score:number;
}

function ScoreCard({score}:Props){

    return(

        <div className="card shadow mt-4">

            <div className="card-body text-center">

                <h3 className="text-primary">

                    ATS SCORE

                </h3>

                <h1 className="display-1 text-success">

                    {score}

                </h1>

                <div className="progress mt-3">

                    <div

                        className="progress-bar bg-success"

                        style={{width:`${score}%`}}

                    >

                        {score}%

                    </div>

                </div>

            </div>

        </div>

    );

}

export default ScoreCard;