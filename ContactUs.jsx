import React from 'react';
import { motion } from 'framer-motion';

const ContactUs = () => {
  const primaryPhone = "+919158726731";
  const secondaryPhone = "+918208331593";
  const latitude = "21.195533575077455";
  const longitude = "74.83137778568576";

  const handleCall = (num) => {
    window.location.href = `tel:${num}`;
  };

  const openInGoogleMaps = () => {
    window.open(`https://www.google.com/maps/search/?api=1&query=${latitude},${longitude}`, '_blank');
  };

  return (
    <div className="bg-[#FAF9F6] min-h-screen py-12 px-4 md:px-8 font-sans text-neutral-800">
      <div className="max-w-4xl mx-auto">
        
        {/* Divine Header Banner */}
        <div className="text-center mb-12">
          <span className="text-sm font-bold tracking-widest text-[#B30000] uppercase block mb-2">॥ श्री विश्वकर्मा प्रसन्न ॥</span>
          <h2 className="text-3xl md:text-4xl font-extrabold text-[#4A0000] mb-4">
            गोविंदा ॲग्रो इंजिनिअरिंग व वेल्डिंग वर्क्स
          </h2>
          <p className="text-neutral-500 font-medium">Govinda Agro Engineering & Welding Works, Nardana</p>
          <div className="w-24 h-1 bg-[#D4AF37] mx-auto rounded-full mt-4" />
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-8 items-start">
          
          {/* Column 1: Proprietor Details and Quick Call Contacts */}
          <motion.div
            initial={{ opacity: 0, x: -30 }}
            animate={{ opacity: 1, x: 0 }}
            className="bg-white p-8 rounded-2xl border border-neutral-100 shadow-md space-y-6"
          >
            <div>
              <span className="text-xs uppercase tracking-widest text-[#D4AF37] font-bold block mb-1">PROPRIETOR / संचालक</span>
              <h3 className="text-2xl font-black text-[#4A0000]">मनोज चंपालाल लोहार (राठोड)</h3>
              <p className="text-sm text-neutral-400 font-medium tracking-wide">Manoj Champalal Lohar (Rathod)</p>
            </div>

            <hr className="border-neutral-100" />

            {/* Tap-to-Call Buttons for both mobile numbers */}
            <div className="space-y-4">
              <span className="text-xs uppercase tracking-widest text-neutral-400 font-bold block">संपर्क करा / TAP TO CALL</span>
              
              {/* Primary Mobile */}
              <button
                onClick={() => handleCall(primaryPhone)}
                className="flex items-center justify-between w-full p-4 rounded-xl bg-orange-50 hover:bg-orange-100 border border-orange-200 transition-colors duration-200 text-left"
              >
                <div>
                  <span className="text-xs text-orange-600 font-bold block">Primary Number (मुख्य नंबर)</span>
                  <span className="text-base font-extrabold text-neutral-800">{primaryPhone}</span>
                </div>
                <div className="p-2.5 rounded-full bg-[#B30000] text-white">
                  <svg className="w-5 h-5 fill-current" viewBox="0 0 20 20">
                    <path d="M2 3a1 1 0 011-1h2.153a1 1 0 01.986.836l.74 4.435a1 1 0 01-.54 1.06l-1.548.773a11.037 11.037 0 006.105 6.105l.774-1.548a1 1 0 011.059-.54l4.435.74a1 1 0 01.836.986V17a1 1 0 01-1 1h-2C7.82 18 2 12.18 2 5V3z" />
                  </svg>
                </div>
              </button>

              {/* Secondary Mobile */}
              <button
                onClick={() => handleCall(secondaryPhone)}
                className="flex items-center justify-between w-full p-4 rounded-xl bg-orange-50 hover:bg-orange-100 border border-orange-200 transition-colors duration-200 text-left"
              >
                <div>
                  <span className="text-xs text-orange-600 font-bold block">Secondary Number (दुसरा नंबर)</span>
                  <span className="text-base font-extrabold text-neutral-800">{secondaryPhone}</span>
                </div>
                <div className="p-2.5 rounded-full bg-[#4A0000] text-white">
                  <svg className="w-5 h-5 fill-current" viewBox="0 0 20 20">
                    <path d="M2 3a1 1 0 011-1h2.153a1 1 0 01.986.836l.74 4.435a1 1 0 01-.54 1.06l-1.548.773a11.037 11.037 0 006.105 6.105l.774-1.548a1 1 0 011.059-.54l4.435.74a1 1 0 01.836.986V17a1 1 0 01-1 1h-2C7.82 18 2 12.18 2 5V3z" />
                  </svg>
                </div>
              </button>
            </div>

            {/* Address Details */}
            <div className="space-y-2">
              <span className="text-xs uppercase tracking-widest text-neutral-400 font-bold block">वर्कशॉप पत्ता / Address</span>
              <p className="text-sm text-neutral-600 leading-relaxed font-bold">
                M. D. Collage समोर, अमळनेर रोड, नरडाणा, ता. शिंदखेडा, जि. धुळे, ४२५४०४
              </p>
            </div>
          </motion.div>

          {/* Column 2: Interactive map component view */}
          <motion.div
            initial={{ opacity: 0, x: 30 }}
            animate={{ opacity: 1, x: 0 }}
            className="bg-white p-6 rounded-2xl border border-neutral-100 shadow-md space-y-6"
          >
            <div className="flex justify-between items-center">
              <h4 className="text-lg font-bold text-[#4A0000]">वर्कशॉप मॅप स्थान</h4>
              <span className="text-xs bg-[#D4AF37]/20 text-[#4A0000] border border-[#D4AF37]/50 px-2.5 py-1 rounded-full font-bold">Nardana, Dhule</span>
            </div>

            {/* Embedded maps or mock vector visual of location pointing to Nardana station */}
            <div className="relative h-64 bg-neutral-100 rounded-xl border border-neutral-200 overflow-hidden flex items-center justify-center">
              {/* Map background illustration representing Nardana crossroads */}
              <div className="absolute inset-0 bg-neutral-200 opacity-60 flex flex-col justify-between p-4 pointer-events-none">
                <div className="h-4 bg-white/80 rounded w-24 self-start" />
                <div className="h-4 bg-white/80 rounded w-16 self-end" />
              </div>
              <div className="absolute w-full h-1 bg-amber-500/30 transform rotate-12" />
              <div className="absolute w-1 h-full bg-amber-500/30 transform -rotate-45" />

              {/* Pin representation */}
              <div className="relative z-10 flex flex-col items-center">
                <motion.div
                  animate={{ y: [0, -8, 0] }}
                  transition={{ repeat: Infinity, duration: 2, ease: "easeInOut" }}
                  className="w-10 h-10 bg-[#B30000] rounded-full flex items-center justify-center text-white font-extrabold shadow-lg border-2 border-white"
                >
                  📍
                </motion.div>
                <div className="mt-2 bg-[#4A0000] text-[#D4AF37] border border-[#D4AF37]/40 text-xs font-bold px-3 py-1.5 rounded-lg shadow-md whitespace-nowrap">
                  गोविंदा ॲग्रो (नरडाणा)
                </div>
              </div>
            </div>

            {/* Action directions button */}
            <button
              onClick={openInGoogleMaps}
              className="w-full py-3 px-4 bg-[#4A0000] hover:bg-[#340000] text-white font-bold text-sm rounded-xl flex items-center justify-center gap-2 shadow-md transition-colors duration-200"
            >
              <span>गुगल मॅपवर दिशा मिळवा (Get Directions)</span>
              <svg className="w-5 h-5 fill-current text-[#D4AF37]" viewBox="0 0 20 20">
                <path fillRule="evenodd" d="M5.05 4.05a7 7 0 119.9 9.9L10 18.9l-4.95-4.95a7 7 0 010-9.9zM10 11a2 2 0 100-4 2 2 0 000 4z" clipRule="evenodd" />
              </svg>
            </button>
          </motion.div>

        </div>
      </div>
    </div>
  );
};

export default ContactUs;
