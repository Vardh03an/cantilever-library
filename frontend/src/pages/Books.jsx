import React, {useState, useEffect} from 'react';
import axios from 'axios';

export default function Books(){
  const [books, setBooks] = useState([]);
  const [title, setTitle] = useState('');
  const [author, setAuthor] = useState('');

  useEffect(()=>{ fetchBooks(); },[]);

  const fetchBooks = async()=>{
    const res = await axios.get("http://localhost:8080/api/books");
    setBooks(res.data);
  }

  const addBook = async()=>{
    await axios.post("http://localhost:8080/api/books",{title,author});
    setTitle(''); setAuthor('');
    fetchBooks();
  }

  return (
    <div>
      <h2>Books</h2>
      <div style={{display:'flex',gap:8,marginBottom:10}}>
        <input placeholder="Title" value={title} onChange={e=>setTitle(e.target.value)} />
        <input placeholder="Author" value={author} onChange={e=>setAuthor(e.target.value)} />
        <button onClick={addBook}>Add</button>
      </div>
      <ul>
        {books.map(b=><li key={b.id}>{b.title} by {b.author} ({b.available ? "Available" : "Issued"})</li>)}
      </ul>
    </div>
  )
}
