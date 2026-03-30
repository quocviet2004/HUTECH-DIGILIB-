import React, { useState, useEffect } from 'react';
import '../css/AdminPage.css';

const AdminPage = () => {
  // 1. CÁC TRẠNG THÁI (STATE)
  const [activeTab, setActiveTab] = useState('BOOKS'); 
  const [loading, setLoading] = useState(false);
  const [imageFile, setImageFile] = useState(null);

  const [books, setBooks] = useState([]);
  const [showBookModal, setShowBookModal] = useState(false);
  const [newBook, setNewBook] = useState({
    title: '', author: '', publishYear: '', category: '', status: 'AVAILABLE', is_copyrighted: false, content: ''
  });

  const [news, setNews] = useState([]);
  const [showNewsModal, setShowNewsModal] = useState(false);
  const [newArticle, setNewArticle] = useState({ title: '', content: '' });

  // 2. TỰ ĐỘNG LOAD DỮ LIỆU KHI VÀO TRANG
  useEffect(() => {
    refreshData();
  }, []);

  const refreshData = () => {
    fetch('http://localhost:8080/api/books/danhsach')
      .then(res => res.json())
      .then(data => setBooks(data))
      .catch(err => console.log("Lỗi load sách:", err));
      
    fetch('http://localhost:8080/api/news/danhsach')
      .then(res => res.json())
      .then(data => setNews(data))
      .catch(err => console.log("Lỗi load tin tức:", err));
  };

  // ==========================================
  // 3. CÁC HÀM XỬ LÝ XÓA DỮ LIỆU
  // ==========================================
  const handleDeleteBook = async (id) => {
    if (!window.confirm("⚠️ Ní có chắc muốn xóa cuốn sách này không? Dữ liệu sẽ bay màu vĩnh viễn đó!")) return;
    try {
      const res = await fetch(`http://localhost:8080/api/books/xoa/${id}`, { method: 'DELETE' });
      if (res.ok) {
        setBooks(books.filter(book => book.id !== id));
      } else {
        alert("❌ Lỗi khi xóa sách!");
      }
    } catch (error) { alert("❌ Lỗi kết nối API!"); }
  };

  const handleDeleteNews = async (id) => {
    if (!window.confirm("⚠️ Ní có chắc muốn xóa bản tin này không?")) return;
    try {
      const res = await fetch(`http://localhost:8080/api/news/xoa/${id}`, { method: 'DELETE' });
      if (res.ok) {
        setNews(news.filter(item => item.id !== id));
      } else {
        alert("❌ Lỗi khi xóa bản tin!");
      }
    } catch (error) { alert("❌ Lỗi kết nối API!"); }
  };

  // ==========================================
  // 4. CÁC HÀM QUẢN LÝ KHÁC
  // ==========================================
  const handleToggleSuggest = async (bookId) => {
    try {
      const res = await fetch(`http://localhost:8080/api/books/${bookId}/toggle-suggest`, { method: 'POST' });
      if (res.ok) refreshData();
    } catch (error) { alert("Lỗi cập nhật Gợi ý!"); }
  };

  const handleAddBook = async (e) => {
    e.preventDefault();
    if (!newBook.title) return alert("Vui lòng nhập tên sách");
    setLoading(true);
    try {
      let finalCoverPath = '';
      if (imageFile) {
        const formData = new FormData();
        formData.append('file', imageFile);
        const uploadRes = await fetch('http://localhost:8080/api/images/upload', { method: 'POST', body: formData });
        if (uploadRes.ok) finalCoverPath = await uploadRes.text(); 
      }
      const bookToSave = { 
        ...newBook,
        is_premium: Boolean(newBook.is_copyrighted),
        is_copyrighted: Boolean(newBook.is_copyrighted), 
        is_suggested: false, 
        image_link: finalCoverPath ? `http://localhost:8080${finalCoverPath}` : null 
      };
      const saveRes = await fetch('http://localhost:8080/api/books/them', {
        method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(bookToSave)
      });
      if (saveRes.ok) {
        refreshData();
        setShowBookModal(false);
        setNewBook({ title: '', author: '', publishYear: '', category: '', status: 'AVAILABLE', is_copyrighted: false, content: '' });
        setImageFile(null);
        alert("🎉 Đã lưu sách thành công!");
      }
    } catch (error) { alert("❌ Lỗi API!"); }
    setLoading(false);
  };

  const handleAddNews = async (e) => {
    e.preventDefault();
    if (!newArticle.title) return alert("Vui lòng nhập tiêu đề tin tức");
    setLoading(true);
    try {
      let finalImagePath = '';
      if (imageFile) {
        const formData = new FormData();
        formData.append('file', imageFile);
        const uploadRes = await fetch('http://localhost:8080/api/images/upload', { method: 'POST', body: formData });
        if (uploadRes.ok) finalImagePath = await uploadRes.text(); 
      }
      const newsToSave = { 
        title: newArticle.title,
        content: newArticle.content,
        imageLink: finalImagePath ? `http://localhost:8080${finalImagePath}` : null 
      };
      const saveRes = await fetch('http://localhost:8080/api/news/them', {
        method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(newsToSave)
      });
      if (saveRes.ok) {
        refreshData();
        setShowNewsModal(false);
        setNewArticle({ title: '', content: '' });
        setImageFile(null);
        alert("🎉 Đã đăng tin tức thành công!");
      }
    } catch (error) { alert("❌ Lỗi API!"); }
    setLoading(false);
  };

  return (
    <div className="admin-layout">
      {/* SIDEBAR TỐI GIẢN */}
      <aside className="admin-sidebar">
        <div className="admin-brand">HUTECH ADMIN</div>
        <ul className="sidebar-menu">
          <li className={activeTab === 'BOOKS' ? 'active' : ''} onClick={() => setActiveTab('BOOKS')}>Quản lý Tủ Sách</li>
          <li className={activeTab === 'NEWS' ? 'active' : ''} onClick={() => setActiveTab('NEWS')}>Quản lý Tin Tức</li>
        </ul>
      </aside>

      <main className="admin-main">
        {activeTab === 'BOOKS' && (
          <>
            <header className="admin-header"><h2>Quản lý Tủ Sách</h2></header>
            <section className="admin-card">
              <div style={{display: 'flex', justifyContent: 'space-between', marginBottom: '20px'}}>
                <h3>Danh mục sách ({books.length})</h3>
                <button className="btn-add" onClick={() => setShowBookModal(true)}>+ Thêm sách thật</button>
              </div>
              <table className="admin-table">
                <thead><tr><th>Bìa</th><th>Tên Sách</th><th>Chính sách</th><th>Gợi ý Home</th><th>Hành Động</th></tr></thead>
                <tbody>
                  {books.map(book => (
                    <tr key={book.id}>
                      <td><img src={book.image_link || book.imageLink || 'https://placehold.co/50x70?text=No+Cover'} style={{width: '50px', height: '70px', objectFit: 'cover'}} alt="bia" /></td>
                      <td><strong>{book.title}</strong></td>
                      <td>{(book.is_copyrighted || book.isCopyrighted) ? <span style={{color: '#ffcc00'}}>💎 VIP</span> : 'Miễn phí'}</td>
                      <td>
                        <button onClick={() => handleToggleSuggest(book.id)} style={{ backgroundColor: (book.is_suggested || book.isSuggested) ? '#dc3545' : '#28a745', color: 'white', border: 'none', padding: '5px 10px', borderRadius: '4px', cursor: 'pointer' }}>
                          {(book.is_suggested || book.isSuggested) ? 'Gỡ Home' : 'Đưa lên Home'}
                        </button>
                      </td>
                      <td>
                        <button className="btn-delete" onClick={() => handleDeleteBook(book.id)}>Xóa</button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </section>
          </>
        )}

        {activeTab === 'NEWS' && (
          <>
            <header className="admin-header"><h2>Quản lý Tin Tức</h2></header>
            <section className="admin-card">
              <div style={{display: 'flex', justifyContent: 'space-between', marginBottom: '20px'}}>
                <h3>Danh sách bản tin ({news.length})</h3>
                <button className="btn-add" onClick={() => setShowNewsModal(true)}>+ Đăng tin mới</button>
              </div>
              <table className="admin-table">
                <thead><tr><th>Ảnh Minh họa</th><th>Tiêu đề bài viết</th><th>Ngày đăng</th><th>Hành Động</th></tr></thead>
                <tbody>
                  {news.map(item => (
                    <tr key={item.id}>
                      <td><img src={item.imageLink || 'https://placehold.co/100x60?text=News'} style={{width: '100px', height: '60px', objectFit: 'cover', borderRadius: '4px'}} alt="news" /></td>
                      <td><strong>{item.title}</strong></td>
                      <td>{new Date(item.createdAt).toLocaleDateString('vi-VN')}</td>
                      <td>
                        <button className="btn-delete" onClick={() => handleDeleteNews(item.id)}>Xóa</button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </section>
          </>
        )}
      </main>

      {/* MODAL THÊM SÁCH */}
      {showBookModal && (
        <div className="admin-modal-overlay">
          <div className="admin-modal" style={{width: '600px'}}>
            <h2>Thêm Sách Thật (Từ máy tính)</h2>
            <form onSubmit={handleAddBook}>
              <div style={{display: 'flex', gap: '20px'}}>
                <div style={{flex: 1}}>
                  <div className="form-group"><label>Tên sách (*)</label><input type="text" name="title" required onChange={(e) => setNewBook({...newBook, title: e.target.value})} /></div>
                  <div className="form-group"><label>Tác giả</label><input type="text" name="author" onChange={(e) => setNewBook({...newBook, author: e.target.value})} /></div>
                  <div className="form-group"><label>Năm xuất bản</label><input type="number" name="publishYear" onChange={(e) => setNewBook({...newBook, publishYear: e.target.value})} /></div>
                </div>
                <div style={{width: '150px', textAlign: 'center'}}>
                  <label>Ảnh bìa</label>
                  <div style={{width: '150px', height: '200px', border: '1px dashed #ccc', marginTop: '5px', background: '#f8f9fa', display: 'flex', justifyContent: 'center', alignItems: 'center'}}>
                    {imageFile ? <img src={URL.createObjectURL(imageFile)} style={{width:'100%', height:'100%', objectFit: 'cover'}} alt="preview"/> : '+'}
                  </div>
                  <input type="file" onChange={(e) => setImageFile(e.target.files[0])} style={{marginTop: '10px', width: '100%'}}/>
                </div>
              </div>
              <div className="form-group" style={{marginTop: '15px'}}>
                <label>Nội dung cuốn sách (LONGTEXT)</label>
                <textarea name="content" onChange={(e) => setNewBook({...newBook, content: e.target.value})} rows="6" style={{width: '100%'}}></textarea>
              </div>
              <div className="form-group" style={{display: 'flex', alignItems: 'center', gap: '10px', marginTop: '10px'}}>
                <input type="checkbox" onChange={(e) => setNewBook({...newBook, is_copyrighted: e.target.checked})} style={{width: '20px', height: '20px'}}/>
                <label style={{color: '#003366', fontWeight: 'bold'}}>💎 Đây là sách độc quyền (VIP)</label>
              </div>
              <div className="modal-actions" style={{marginTop: '20px', display: 'flex', justifyContent: 'flex-end', gap: '10px'}}>
                <button type="button" onClick={() => { setShowBookModal(false); setImageFile(null); }} style={{padding: '10px 20px', cursor: 'pointer'}}>Hủy</button>
                <button type="submit" className="btn-add" disabled={loading}>{loading ? "Đang lưu..." : "Lưu Sách Thật"}</button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* MODAL THÊM TIN TỨC */}
      {showNewsModal && (
        <div className="admin-modal-overlay">
          <div className="admin-modal" style={{width: '700px'}}>
            <h2>Đăng Tin Tức / Thông Báo Mới</h2>
            <form onSubmit={handleAddNews}>
              <div className="form-group">
                <label>Tiêu đề bản tin (*)</label>
                <input type="text" required value={newArticle.title} onChange={(e) => setNewArticle({...newArticle, title: e.target.value})} style={{width: '100%', padding: '10px'}} />
              </div>
              
              <div className="form-group" style={{marginTop: '15px'}}>
                <label>Ảnh minh họa (Banner bài viết)</label>
                <input type="file" onChange={(e) => setImageFile(e.target.files[0])} style={{marginTop: '5px', width: '100%'}}/>
                {imageFile && <img src={URL.createObjectURL(imageFile)} style={{height: '100px', marginTop: '10px', borderRadius: '5px'}} alt="preview"/>}
              </div>

              <div className="form-group" style={{marginTop: '15px'}}>
                <label>Nội dung chi tiết bài viết (Hỗ trợ xuống dòng)</label>
                <textarea value={newArticle.content} onChange={(e) => setNewArticle({...newArticle, content: e.target.value})} rows="10" style={{width: '100%', padding: '10px'}}></textarea>
              </div>

              <div className="modal-actions" style={{marginTop: '20px', display: 'flex', justifyContent: 'flex-end', gap: '10px'}}>
                <button type="button" onClick={() => { setShowNewsModal(false); setImageFile(null); }} style={{padding: '10px 20px', cursor: 'pointer'}}>Hủy</button>
                <button type="submit" className="btn-add" disabled={loading} style={{backgroundColor: '#e67e22'}}>{loading ? "Đang đăng..." : "Đăng Bản Tin"}</button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default AdminPage;