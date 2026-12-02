import { useState } from "react"

export default ValidationForm(){
  const [formData,setFormData]=useState({
    name:"",
    email:"",
    password:"",
    confirmPassword:""
  });
  const [error,setError]=useState("");
  const [loading,setLoading]=useState(false);
  const [message,setMessage]=useState("");

  // 1.handle input changes
  function handleChange(e){
    const {name,value}=e.target;
    setFormData(prev=>({
      ...prev,
      [name]:value
    }));

    //clear the error for the change field
    setErrors(prev=>({
      ...prev,
      [name]:""
    }));
    setMessage("");
  }

  // 2.validate form 
  function validationForm(){

    const newErrors={};
    if(!formData.name.trim()){
      newErrors.name="Name is Required";
    }
    if(!formData.email.trim()){
      newErrors.email="Name is email";
    }
    else if(!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(formData.email)){
      newErrors.email="Enter a valid email";
    }
    if(!formData.password){
      newErrors.password="password is requried";
    }
    else if(formData.password.length<8){
      newErrors.password="Enter a valid length password";
    }
    if(!formData.confirmPassword){
      newErrors.confirmPassword="please confirm your password";
    }
    else if(formData.password!==formData.confirmPassword){
      newErrors.confirmPassword="password didn't match";
    }
    return newErrors;

  }

  // 3.handle form submission
  async function handleSubmit(e){
    e.preventDefault();
    setMessage("")

    const validationError=validationForm();
    setError(validationError);

    // stop if validation errors occur
    if(Object.keys(validationError).length>0){
      return;
    }
    setLoading(true);
    try{
      // Don't send confirmPassword unless backend requires it
      const [confirmPassword,...requestData]=formData;
      const response=api.post(
        "/register",
        requestData
      );
      setMessage(response.data.message || "Registration succussful");
      //clear the form data
      setFormData({
        name:"",
        email:"",
        password:"",
        confirmPassword:""
      });
      setError({});

    }
    catch(error){
      console.error("API error: ",error);
      if(error.response){
        setMessage(
          error.response.data.message || "registration failed"
        );
      }
      else{
        setMessage("Unable to connect to server")
      }
      
    }
    finally{
      setLoading(false);
    }


  }

  return(
    <div className="">
      <div className="">
      <h2>Validation and error display</h2>
      <form onSubmit={handleSubmit}>
        {/* name */}
        <div className="">
          <input type="text" name="name" placeholder="enter a name" value={formData.name} onChange={handleChange}/>

          {error.name && (
            <p style={{color:"red"}}>
              {error.name}
            </p>
          )}
        </div>
        {/* email */}
        <div className="">
          <input type="text" name="email" placeholder="enter your email" value={formData.email} onChange={handleChange} />
          {error.email && (
            <p style={{color:"red"}}>
              {error.email}
            </p>
          )}
        </div>
        {/* password */}
        <div className="">
          <input type="text" name="password" placeholder="Enter your password" value={formData.password} onChange={handleChange} />
          {error.password && (
            <p style={{color:"red"}}>
              {error.password}
            </p>
          )}
        </div>

        {/* Confirm Password */}
        <div className="">
          <input type="text" name="confirmPassword" value={formData.confirmPassword} placeholder="enter confirmPassword" onChange={handleChange}/>
          {
            error.confirmPassword && (
              <p style={{color:"red"}}>{error.confirmPassword}</p>
            )
          }
        </div>

        <button type="submit" disabled={loading}>
          {loading ? "Registering..." : "Register"}
        </button>
      </form>
      {message && (
        <p>{message}</p>
      )}
    </div>

    </div>
    
  )

}