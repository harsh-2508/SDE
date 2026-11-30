import { useState } from "react";

function App() {
  const [name, setName] = useState("");
  return (
    <form className="">
      <label htmlFor="">Name:</label>
      <input
        type="text"
        value={name}
        onChange={(e) => setName(e.target.value)}
      />
      <button>Submit</button>
    </form>
  );
}

export default App;
