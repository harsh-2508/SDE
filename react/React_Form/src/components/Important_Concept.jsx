import React, { useState } from 'react'
import api from '../api/axiosInstance';




function Important_Concept(){
  // axios connection
  const [loading,setLoading]=useState(false);
  const [axios_message,axios_setMessage]=useState("");



  // 1) handling checkboxes

// a)checkbox
const [agreed,setAgreed]=useState(false);
// b)dropdown
const [course,setCourse]=useState("");
// c) textArea
const [message,setMessage]=useState("");

async function handleSubmit(){
  e.preventDefault();
  setLoading(true);
  axios_setMessage("");

  try{
    const response=await api.post(
      "/register",course,message
    );
    console.log(response.data);
    setMessage("Registration successful!");
    // clear saved data that you have already sended
    setAgreed(false);
    setCourse("");
    setMessage("");
  }
  catch(error){
    console.error("api error:",error);
    setMessage(
      error.response?.data?.message || "something went wrong"
    );
    
  }
  finally{
    setLoading(false);
  }
}
  return (
    <div className="">
      {/* checkbox */}
      <input type="checkbox" checked={agreed} onChange={(e)=>setAgreed(e.target.checked)}/>
      <br />
      {/* dropdown */}
      <select value={course} onChange={(e)=>setCourse(e.target.value)}>
        <option value="">Select Course</option>
        <option value="CSE">CSE</option>
        <option value="ECE">ECE</option>
        <option value="ME">ME</option>
      </select>
      <br />
      {/* textArea */}
      <textarea value={message} onChange={(e)=>setMessage(e.target.value)}></textarea>

    </div>
    
    
  )
}

export default Important_Concept;