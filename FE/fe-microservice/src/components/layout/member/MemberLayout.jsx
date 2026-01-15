import React from 'react';
import { Outlet } from 'react-router-dom';
import Header from './Header';
import Footer from './Footer';
import Modal from '../../common/Modal';
import AuthModalContent from '../../../features/auth/AuthModalContent';
import { useAuth } from '../../../context/AuthContext';
import CartModal from '../../../features/cart/CartModal';

const MemberLayout = () => {
  const { showModal, handleCloseModal } = useAuth();
  
  return (
    <div className="client-layout-wrapper">
      <Header />
      <CartModal />
      <main className="client-main-content">
        <Outlet />
      </main>
      <Footer />
      <Modal show={showModal} onClose={handleCloseModal}>
        <AuthModalContent />
      </Modal>
    </div>
  );
};

export default MemberLayout;