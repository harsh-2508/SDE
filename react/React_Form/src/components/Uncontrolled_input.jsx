
// An uncontrolled input is an input whose value is managed by the DOM (the browser), rather than React state.

import { useRef, useState } from "react";
import api from "../api/axiosInstance";

// React doesn't control its value on every keystroke.

// We generally use a ref to access its value when needed.

// Project 1:Name Input using useRef

function Uncontrolled_input(){
  const [loading,setLoading]=useState(false);
  const [message,setMessage]=useState("");

  const nameRef=useRef(null);
  const [name,setName]=useState("");

  async function handleSubmit(e){
    e.preventDefault();
    const enteredName=nameRef.current.value;
    setName(enteredName);

    setLoading(true);
    setMessage("");
    try{
      const response= await api.put(
        "/register",name
      );
      setMessage("Data saved");

      // clear data
      setName("");
    }
    catch(error){
      console.error("API error:",error);
      setMessage("API error")
      
    }
    finally{
      set
    }

  }

  return(
    <div className="">
      <form onSubmit={handleSubmit}>
        <input type="text" ref={nameRef} placeholder="Enter your name" />
        <button type="submit">Submit</button>
      </form>
      <h3>Your name is: {name}</h3>
    </div>
  )

}
export default Uncontrolled_input;

// useRef creates an object that persists between renders.