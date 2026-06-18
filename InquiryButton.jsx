import React from 'react';
import { motion } from 'framer-motion';

const InquiryButton = ({ productName, phoneNumber = "919158726731" }) => {
  const handleClick = () => {
    const text = `नमस्कार मनोज शेठ, मला ${productName} बद्दल माहिती हवी आहे.`;
    const whatsappUrl = `https://wa.me/${phoneNumber}?text=${encodeURIComponent(text)}`;
    window.open(whatsappUrl, '_blank');
  };

  return (
    <motion.button
      whileHover={{ scale: 1.03, boxShadow: "0 10px 20px rgba(37, 211, 102, 0.2)" }}
      whileTap={{ scale: 0.97 }}
      onClick={handleClick}
      className="flex items-center justify-center gap-3 w-full py-3.5 px-6 rounded-xl bg-[#25D366] text-white font-bold text-base shadow-lg transition-colors duration-200 hover:bg-[#20ba56] focus:outline-none focus:ring-2 focus:ring-[#25D366] focus:ring-offset-2"
    >
      {/* WhatsApp Icon */}
      <svg
        className="w-6 h-6 fill-current"
        viewBox="0 0 24 24"
        xmlns="http://www.w3.org/2000/svg"
      >
        <path d="M.057 24l1.687-6.163c-1.041-1.804-1.588-3.849-1.587-5.946C.06 5.348 5.397.01 12.008.01c3.202.001 6.212 1.246 8.477 3.514 2.266 2.268 3.507 5.28 3.505 8.484-.004 6.657-5.34 11.997-11.953 11.997-2.005-.001-3.973-.502-5.724-1.457L0 24zm6.59-4.846c1.6.95 3.188 1.449 4.825 1.451 5.436 0 9.86-4.37 9.864-9.799.002-2.63-1.023-5.101-2.885-6.965C16.528 1.977 14.053.953 11.425.953 5.989.953 1.565 5.324 1.561 10.75c-.001 1.674.452 3.3 1.311 4.757l-.955 3.486 3.585-.94c1.52.83 3.103 1.251 4.646 1.251zm9.294-7.1c-.247-.124-1.461-.72-1.685-.802-.224-.082-.388-.124-.552.124-.164.248-.636.802-.78 1.031-.143.23-.285.258-.532.134-.247-.125-1.044-.384-1.988-1.229-.735-.656-1.232-1.466-1.376-1.714-.143-.248-.015-.381.109-.504.111-.11.247-.29.37-.435.124-.145.165-.248.248-.414.083-.166.04-.311-.02-.435-.06-.124-.551-1.327-.756-1.815-.2-.48-.403-.414-.552-.422-.143-.007-.307-.008-.472-.008-.164 0-.433.062-.659.311-.226.249-.863.844-.863 2.062 0 1.217.887 2.394.986 2.529.1.135 1.745 2.665 4.228 3.733.59.254 1.052.406 1.41.52.593.189 1.133.162 1.558.098.473-.07 1.461-.597 1.666-1.175.205-.578.205-1.073.143-1.175-.061-.102-.224-.164-.471-.289z" />
      </svg>
      <span>WhatsApp वर चौकशी करा</span>
    </motion.button>
  );
};

export default InquiryButton;
