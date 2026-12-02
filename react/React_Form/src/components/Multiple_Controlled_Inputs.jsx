import { useState } from "react";
import api from "../api/axiosInstance";

function Multiple_Controlled_Inputs(){
  // these two loading and message is used for axios to connect with backend
  const [loading,setLoading]=useState(false);
  const [message,setMessage]=useState("");

  const [formData,setFormData]=useState({
    name:"",
    email:"",
    password:""
  });

  function handleChange(e){
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  }
  async function handleSubmit(e){
    e.preventDefault();
    console.log(formData);
    // axios connection with backend
    setLoading(true);
    setMessage("");
    try{
      const response=await api.post(
        "/register",
        formData
      );
      console.log(response.data);
      setMessage("Successful Registration");

      //clear form data
      setFormData({
        name:"",
        email:"",
        password:""
      });
    }
    catch(error){
      console.error("API error:",error);
      setMessage(error.response?.data?.message || "Something went wrong!");
    }
    finally{
      setLoading(false);
    }
    
  }

  return(
    <div className="">
      <h2>Registration Form</h2>
      <form onSubmit={handleSubmit}>
        <input type="text" name="name" value={formData.name} onChange={handleChange} placeholder="Enter your name"/>
        <br />
        <input type="text" name="email" value={formData.email} onChange={handleChange} placeholder="Enter your email" />
        <br />
        <input type="text" name="password" value={formData.password} onChange={handleChange} placeholder="Enter your password"/>
        <br />
        <button type="submit" disabled={loading}>
          {loading?"Registering":"Register"}
        </button>

      </form>
      <h3>message</h3>
    </div>
  )


}

export default Multiple_Controlled_Inputs;