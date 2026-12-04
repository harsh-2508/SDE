import React from 'react'

const ternary_operator = () => {
  const [login,setIslogin]=useState(true);
    
  
    
    return(
      <div className="">
        <h1>conditional rendering</h1>
          {login ? 
          <button onClick={()=>setIslogin(false)}>LOGOUT</button>: 
           null}
      </div>
    )
}

export default ternary_operator