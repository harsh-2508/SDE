import { useEffect } from "react";

export default function UseEffect1(){
  const [windowWidth,setWindowWidth]=useState(window.innerWidth);
  const handleWidth=()=>{
    setWindowWidth(window.innerWidth);
  }

  useEffect(()=>{
    handleWidth();

    window.addEventListener('resize',handleWidth);
    console.log("event listener added!")

    //cleanup
    return()=>{
      window.removeEventListener('resize',handleWidth);
      console.log("Event Listener removed")
    }
  },[])

  return(
    <div className="">
      <h2>currentWindow Width: {windowWidth}</h2>
    </div>
  )

}