import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import '../css/VipPage.css'; 

const VipPage = () => {
  const navigate = useNavigate();

  // Hàm xử lý giả lập thanh toán thành công
  const handlePaymentSuccess = () => {
    localStorage.setItem('isUserVip', 'true');
    alert("🎉 Thanh toán thành công! Chào mừng hội viên VIP của HUTECH DIGILIB.");
    navigate('/books');
  };

  return (
    <div className="momo-payment-screen">
      <header className="momo-header">
        <button className="momo-back-btn" onClick={() => navigate('/books')}>
          &#x2190; {/* Icon mũi tên quay lại */}
        </button>
        <span className="momo-header-title">Chuyển tiền MoMo</span>
        <div className="momo-header-spacer"></div>
      </header>

      <main className="momo-content">
        
        <div className="momo-card">
          
          <div className="momo-receiver-section">
            <div className="momo-avatar-hutech">🎓</div>
            <div className="momo-receiver-info">
              <span className="momo-receiver-name">Thư viện kỹ thuật số HUTECH</span>
              <span className="momo-receiver-phone">0342723733</span> 
            </div>
          </div>

          <div className="momo-amount-section">
            <span className="momo-amount-label">Số tiền chuyển</span>
            <span className="momo-amount-value">20.000đ</span>
          </div>

          <div className="momo-note-section">
            <span className="momo-note-label">Lời nhắn</span>
            <div className="momo-note-box">
              <strong>Nâng cấp VIP Sinh viên (Vĩnh viễn)</strong>
              <p>Hệ thống HUTECH DIGILIB sẽ tự động mở khóa sách ngay sau khi quét.</p>
            </div>
          </div>

          <div className="momo-qr-section">
            <h3 className="momo-qr-title">Dùng MoMo Quét mã này</h3>
            <div className="momo-qr-frame">
              <img 
                src="https://api.qrserver.com/v1/create-qr-code/?size=200x200&data=https://nhantien.momo.vn/0342723733" 
                alt="MoMo QR Code" 
              />
            </div>
            <p className="momo-scan-instruction">Mở ứng dụng MoMo để quét mã</p>
          </div>

          <div className="momo-card-footer">
            <span>Dịch vụ: Nâng cấp VIP Library</span>
            <span>Mã giao dịch: HT{new Date().getTime()}</span>
          </div>
        </div>

        <div className="momo-action-bar">
          <button className="btn-momo-confirm" onClick={handlePaymentSuccess}>
            Giả lập Thanh Toán
          </button>
          <button className="btn-momo-later" onClick={() => navigate('/books')}>
            Để sau
          </button>
        </div>

      </main>
    </div>
  );
};

export default VipPage;