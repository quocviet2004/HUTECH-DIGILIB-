import React, { useState, useEffect } from 'react';
import { Link, useParams } from 'react-router-dom';
import '../css/ReaderPage.css';

const USER_EMAIL = "viet@gmail.com";

const ReaderPage = () => {
  const { id } = useParams(); 
  const [theme, setTheme] = useState('light'); 
  const [fontSize, setFontSize] = useState(18); 
  const [loading, setLoading] = useState(false);
  const [currentBook, setCurrentBook] = useState(null);

  useEffect(() => {
    setLoading(true);
    // 1. LẤY NỘI DUNG SÁCH TỪ JAVA
    fetch(`http://localhost:8080/api/books/${id}`)
      .then(res => {
        if (!res.ok) throw new Error("Không tìm thấy sách");
        return res.json();
      })
      .then(data => {
        setCurrentBook(data); 

        fetch('http://localhost:8080/api/reading/capnhat', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({
            email: USER_EMAIL,
            bookId: data.id,
            currentPage: 1,  
            totalPages: 100  
          })
        })
        .then(response => response.text())
        .then(msg => console.log("Hệ thống báo:", msg))
        .catch(err => console.error("Lỗi lưu lịch sử:", err));

        // ==========================================
        //  3. GỌI API TĂNG LƯỢT XEM THẬT
        // ==========================================
        fetch(`http://localhost:8080/api/books/${data.id}/view`, { 
          method: 'POST' 
        })
        .then(() => console.log("Đã cộng 1 lượt xem cho sách!"))
        .catch(err => console.error("Lỗi tăng view:", err));

      })
      .catch(err => {
        console.error(err);
        setCurrentBook(null);
      })
      .finally(() => setLoading(false));
  }, [id]);

  return (
    <div className={`reader-container theme-${theme}`}>
      {/* CỘT MỤC LỤC */}
      <div className="reader-sidebar">
        <Link to="/books" className="back-btn">⬅ Tủ Sách</Link>
        <div className="toc-title">Mục lục</div>
        <ul className="toc-list">
          {currentBook ? <li className='active'>{currentBook.title}</li> : <li>Đang tải...</li>}
        </ul>
      </div>

      {/* KHU VỰC ĐỌC CHÍNH */}
      <div className="reader-main">
        <div className="reader-toolbar">
          <div className="tool-group">
            <span style={{fontSize: '14px'}}>Cỡ chữ:</span>
            <button className="tool-btn" onClick={() => setFontSize(f => Math.max(12, f - 2))}>A-</button>
            <button className="tool-btn" onClick={() => setFontSize(f => Math.min(32, f + 2))}>A+</button>
          </div>
          <div className="tool-group">
            <span style={{fontSize: '14px', marginLeft: '20px'}}>Màu nền:</span>
            <div className="theme-circles">
              <div className={`circle light ${theme === 'light' ? 'active' : ''}`} onClick={() => setTheme('light')}></div>
              <div className={`circle sepia ${theme === 'sepia' ? 'active' : ''}`} onClick={() => setTheme('sepia')}></div>
              <div className={`circle dark ${theme === 'dark' ? 'active' : ''}`} onClick={() => setTheme('dark')}></div>
            </div>
          </div>
        </div>

        {/* NỘI DUNG VĂN BẢN */}
        <div className="reader-content-area">
          <div className="book-page">
            {loading ? (
               <h2 style={{textAlign: 'center', marginTop: '50px'}}>⏳ Đang mở sách...</h2>
            ) : currentBook && currentBook.content ? (
              <div>
                  <h2 className="book-chapter-title" style={{ fontSize: `${fontSize + 8}px` }}>{currentBook.title}</h2>
                  
                  {/* Chia đoạn nội dung */}
                  {currentBook.content.split('\n').map((paragraph, idx) => (
                    <p key={idx} className="book-text" style={{ fontSize: `${fontSize}px` }}>
                      {paragraph}
                    </p>
                  ))}
              </div>
            ) : (
              <div style={{textAlign: 'center', marginTop: '50px'}}>
                <h2>📭 Nội dung trống</h2>
                <p>Ní vui lòng kiểm tra lại nội dung sách trong Admin.</p>
              </div>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

export default ReaderPage;