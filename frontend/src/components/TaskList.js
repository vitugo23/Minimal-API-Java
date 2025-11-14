import React from 'react';

export default function TaskList({ tasks }) {
  if (!tasks || tasks.length === 0) return <p>No tasks</p>;
  return (
    <ul>
      {tasks.map(t => <li key={t.id}>{t.title} - {t.completed ? '✔️' : '❌'}</li>)}
    </ul>
  );
}
