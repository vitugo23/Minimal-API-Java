import React, { useEffect, useState } from 'react';
import TaskList from './components/TaskList';

const apiBase = process.env.REACT_APP_API_URL || "http://localhost:8080";

function App() {
  const [tasks, setTasks] = useState([]);
  const [title, setTitle] = useState('');
  const [token, setToken] = useState(localStorage.getItem('jwt') || '');

  useEffect(()=>{ if(token) localStorage.setItem('jwt', token); loadTasks(); }, [token]);

  async function loadTasks() {
    const res = await fetch(`${apiBase}/api/tasks`, { headers: token ? { Authorization: 'Bearer '+token } : {} });
    if (res.ok) setTasks(await res.json());
    else setTasks([]);
  }

  async function addTask(){
    await fetch(`${apiBase}/api/tasks`, {
      method: 'POST',
      headers: { 'Content-Type':'application/json', Authorization: token ? 'Bearer '+token : '' },
      body: JSON.stringify({ title, completed:false })
    });
    setTitle('');
    loadTasks();
  }

  async function registerDemo(){
    const res = await fetch(`${apiBase}/api/auth/register`, {
      method:'POST', headers:{ 'Content-Type':'application/json' }, body: JSON.stringify({ username:'demo', password:'demo' })
    });
    const j = await res.json();
    if (j.token) setToken(j.token);
  }

  async function loginDemo(){
    const res = await fetch(`${apiBase}/api/auth/login`, {
      method:'POST', headers:{ 'Content-Type':'application/json' }, body: JSON.stringify({ username:'demo', password:'demo' })
    });
    const j = await res.json();
    if (j.token) setToken(j.token);
  }

  return (
    <div style={{padding:20}}>
      <h1>Task App (React)</h1>
      <div style={{marginBottom:10}}>
        <button onClick={registerDemo}>Register demo/demo</button>
        <button onClick={loginDemo} style={{marginLeft:8}}>Login demo/demo</button>
      </div>
      <div style={{marginTop:10}}>
        <input value={title} onChange={e=>setTitle(e.target.value)} placeholder="Task title" />
        <button onClick={addTask}>Add</button>
      </div>
      <TaskList tasks={tasks} />
    </div>
  );
}

export default App;
