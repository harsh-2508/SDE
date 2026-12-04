import { useState } from "react";

export default function IF_ELSE_RENDERING(){
  // WE WILL LOGOUT LOGIN USING CONDITION -> IF ELSE

  const [login,setIslogin]=useState(false);
  let button;

  if(login){
    button=<button onClick={()=>setIslogin(false)}>LOGOUT</button>
  }
  else{
    button=<button onClick={()=>setIslogin(true)}>LOGIN</button>
  }
  return(
    <div className="">
      <h1>conditional rendering</h1>
        {button}
    </div>
  )

}