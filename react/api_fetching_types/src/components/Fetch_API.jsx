import React, { useEffect, useState } from "react";

const Fetch_API = () => {
  const [loading, setLoading] = useState(true);
  const [data, setData] = useState([]);
  const[error, setError] = useState("");

  const Fetch_Data = async () => {
    try {
      const response = await fetch(
        "https://jsonplaceholder.typicode.com/posts",
      );
      if (!response.ok) {
        throw new error("Response not ok");
      }
      const fetchedData = await response.json();
      setData(fetchedData);
      console.log(fetchedData);
    } catch (error) {
      setError(error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(()=>{
    Fetch_Data();
  },[]);

  return <div>
    <ul>
      {data.map((post)=>{
        return <li>{post.id} & {post.title}</li>
      })}
    </ul>
  </div>;
};

export default Fetch_API;
