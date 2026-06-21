type Props={

    suggestions:string[];

}

function SuggestionCard({suggestions}:Props){

    return(

        <div className="card shadow">

            <div className="card-body">

                <h3>

                    💡 Suggestions

                </h3>

                <ul className="mt-3">

                    {suggestions.map((item,index)=>(

                        <li key={index}>

                            {item}

                        </li>

                    ))}

                </ul>

            </div>

        </div>

    )

}

export default SuggestionCard;