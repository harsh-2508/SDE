import React, { useEffect } from 'react'

const axios_api = () => {
  const [data,setData]=useState([]);
  const [error,setError]=useState("");
  const [loading,setLoading]=useState(false);
  const axios_fetch=()=>{
    setLoading(true);
    try{
      const response=api.get("link");
      setData(response.data);
    }catch(err){
      setError(err);
    }
    finally{
      setLoading(false);
    }
  }

  useEffect(()=>{
    axios_api();
  },[])

  return (
    <div>axios_api</div>

  )
}

export default axios_api