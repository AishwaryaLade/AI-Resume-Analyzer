// interface Props {
//   title: string;
//   skills: string[];
//   color: string;
// }

// function SkillsCard({ title, skills, color }: Props) {
//   return (
//     <div className="card shadow mt-4">

//       <div className="card-header bg-light">

//         <h4 className={color}>{title}</h4>

//       </div>

//       <div className="card-body">

//         {skills.length === 0 ? (

//           <p>No Data</p>

//         ) : (

//           <div className="d-flex flex-wrap gap-2">

//             {skills.map((skill, index) => (

//               <span
//                 key={index}
//                 className={`badge ${color === "text-success"
//                   ? "bg-success"
//                   : "bg-danger"} fs-6`}
//               >
//                 {skill}
//               </span>

//             ))}

//           </div>

//         )}

//       </div>

//     </div>
//   );
// }

// export default SkillsCard;
type Props = {

    title:string;

    items:string[];

    color:string;

};

function SkillCard({title,items,color}:Props){

    return(

        <div className="card shadow h-100">

            <div className="card-body">

                <h4 className={color}>

                    {title}

                </h4>

                <ul className="mt-3">

                    {items.map((item,index)=>(

                        <li key={index}>

                            {item}

                        </li>

                    ))}

                </ul>

            </div>

        </div>

    )

}

export default SkillCard;