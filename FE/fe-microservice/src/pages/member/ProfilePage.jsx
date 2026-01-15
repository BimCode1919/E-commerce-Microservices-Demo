import React, { useEffect, useState } from 'react';
import { getUserProfile, updateUserProfile } from '../../api/userApi';
import Modal from '../../components/common/Modal'; // đường dẫn tùy theo cấu trúc dự án
import styles from './ProfilePage.module.css';

const ProfilePage = () => {
    const [user, setUser] = useState(null);
    const [error, setError] = useState("");
    const [showModal, setShowModal] = useState(false);
    const [formData, setFormData] = useState({
        firstName: '',
        lastName: '',
        email: '',
        phoneNumber: '',
        address: ''
    });

    useEffect(() => {
        const fetchUser = async () => {
            try {
                const data = await getUserProfile();
                setUser(data);
                setFormData(data); // prefill form
            } catch (err) {
                console.error("Lỗi khi gọi getUserProfile:", err);
                setError("Không thể tải thông tin người dùng");
            }
        };
        fetchUser();
    }, []);

    const handleChange = (e) => {
        setFormData(prev => ({
            ...prev,
            [e.target.name]: e.target.value
        }));
    };

    const handleUpdate = async () => {
        try {
            const updated = await updateUserProfile(formData);
            setUser(updated);
            setShowModal(false);
        } catch (err) {
            console.error("Lỗi khi cập nhật người dùng:", err);
            alert("Cập nhật thất bại");
        }
    };

    if (error) return <p>{error}</p>;
    if (!user) return <p>Đang tải...</p>;

    return (
        <div className={styles.container}>
            <h2>Thông tin người dùng</h2>
            <div className={styles['user-info']}>
                <p>Họ tên: {user.firstName} {user.lastName}</p>
                <p>Email: {user.email}</p>
                <p>Số điện thoại: {user.phoneNumber}</p>
                <p>Địa chỉ: {user.address}</p>
            </div>
            <button className={styles['update-button']} onClick={() => setShowModal(true)}>Cập nhật</button>

            <Modal show={showModal} onClose={() => setShowModal(false)}>
                <div className={styles['modal-form']}>
                    <h3>Cập nhật thông tin</h3>
                    <input name="firstName" value={formData.firstName} onChange={handleChange} placeholder="Họ" />
                    <input name="lastName" value={formData.lastName} onChange={handleChange} placeholder="Tên" />
                    <input name="email" value={formData.email} onChange={handleChange} placeholder="Email" />
                    <input name="phoneNumber" value={formData.phoneNumber} onChange={handleChange} placeholder="Số điện thoại" />
                    <input name="address" value={formData.address} onChange={handleChange} placeholder="Địa chỉ" />
                    <button onClick={handleUpdate}>Lưu</button>
                    <button onClick={() => setShowModal(false)}>Hủy</button>
                </div>
            </Modal>
        </div>
    );
};

export default ProfilePage;
