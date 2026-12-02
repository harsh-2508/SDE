import React, { useEffect } from 'react'

const Fetch_API2 = () => {

  const [data,setData]=useState([]);
  const [loading,setLoading]=useState(true);
  const [errors,setErrors]=useState(null);

  const fetch_data= async ()=>{
    try{
      const response=await fetch("www.google.com");
      if(!response.ok){
        throw new error(`http error status code:${response.status}`);
      }
      const fetched_data=response.json();
      setData(fetched_data);

    }
    catch(error){
      setErrors(error);
    }finally{
      setLoading(false);
    }
  }
  useEffect(()=>{
    fetch_data();
  },[]);

  return (
    <div>Fetch_API2

      <ul>
        {data.map((user)=>{
          <li>{user.id}</li>
        })}
      </ul>
    </div>

  )
}

export default Fetch_API2