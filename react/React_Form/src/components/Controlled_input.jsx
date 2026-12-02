import { useState } from "react";

// A controlled input is an input whose value is controlled by React state. React state decides what value is displayed inside the input field.
// 
// Project 1: Name Input

function NameForm() {

  const [name, setName] = useState("");

  return (
    <div>
      <h2>Name Form</h2>

      <input
        type="text"
        value={name}
        onChange={(e) => setName(e.target.value)}
        placeholder="Enter your name"
      />

      <h3>Your name is: {name}</h3>
    </div>
  );
}

export default NameForm;