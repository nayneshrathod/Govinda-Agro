import React from 'react';
import { motion } from 'framer-motion';

const SplashScreen = ({ onNavigateToHome }) => {
  return (
    <div className="relative flex flex-col items-center justify-center min-h-screen w-full bg-gradient-to-b from-[#800000] to-[#4D0000] text-white overflow-hidden font-sans">
      {/* Decorative sunbeams/rays background */}
      <div className="absolute inset-0 opacity-10 bg-[radial-gradient(circle_at_center,_var(--tw-gradient-stops))] from-amber-400 via-transparent to-transparent pointer-events-none" />
      
      <div className="z-10 flex flex-col items-center max-w-md px-6 text-center">
        {/* Divine Tagline at top with slide-in from top */}
        <motion.p
          initial={{ y: -50, opacity: 0 }}
          animate={{ y: 0, opacity: 1 }}
          transition={{ duration: 0.8, ease: "easeOut" }}
          className="text-amber-400 font-bold text-lg tracking-wider mb-8 drop-shadow-[0_2px_4px_rgba(0,0,0,0.5)]"
        >
          || श्री विश्वकर्मा प्रसन्न ||
        </motion.p>

        {/* Circular Tilak Logo with fade-in and scale animation */}
        <motion.div
          initial={{ scale: 0.6, opacity: 0 }}
          animate={{ scale: 1, opacity: 1 }}
          transition={{ duration: 1.0, ease: "easeOut", delay: 0.2 }}
          className="relative w-44 h-44 flex items-center justify-center rounded-full bg-white/10 hover:bg-white/15 transition-all duration-300 p-4 border-2 border-amber-400/30 mb-8 shadow-2xl shadow-amber-500/10"
        >
          {/* SVG representation of the circular Tilak logo */}
          <svg viewBox="0 0 108 108" className="w-full h-full drop-shadow-[0_4px_8px_rgba(0,0,0,0.4)]">
            {/* Outer Ring 1 */}
            <circle cx="54" cy="54" r="32" stroke="#FFFFD7" strokeWidth="1.5" fill="none" opacity="0.9" />
            {/* Outer Ring 2 (Concentric) */}
            <circle cx="54" cy="54" r="28" stroke="#FFFFD7" strokeWidth="0.8" fill="none" opacity="0.7" />
            
            {/* Left Wing corresponding to the Sacred White Namam */}
            <path
              d="M 38,36 Q 38,58 48,62 L 51,62 Q 44,52 44,36 Z"
              fill="#FFFFFF"
              stroke="#B30000"
              strokeWidth="0.5"
            />
            {/* Right Wing corresponding to the Sacred White Namam */}
            <path
              d="M 70,36 Q 70,58 60,62 L 57,62 Q 64,52 64,36 Z"
              fill="#FFFFFF"
              stroke="#B30000"
              strokeWidth="0.5"
            />
            {/* Central Saffron Red Flame */}
            <path
              d="M 54,36 Q 50,47 51,57 L 57,57 Q 58,47 54,36 Z"
              fill="#D32F2F"
              stroke="#FFFFD7"
              strokeWidth="0.5"
            />
            {/* Base Dot (White Outer) */}
            <circle cx="54" cy="64.5" r="3.2" fill="#FFFFFF" stroke="#B30000" strokeWidth="0.5" />
            {/* Base Dot (Red Inner) */}
            <circle cx="54" cy="64.5" r="1.5" fill="#D32F2F" />
          </svg>
        </motion.div>

        {/* Business Title sliding in from bottom */}
        <motion.div
          initial={{ y: 50, opacity: 0 }}
          animate={{ y: 0, opacity: 1 }}
          transition={{ duration: 0.8, ease: "easeOut", delay: 0.4 }}
          className="space-y-3"
        >
          <h1 className="text-3xl md:text-4xl font-extrabold tracking-wide text-white drop-shadow-[0_2px_8px_rgba(0,0,0,0.6)] leading-tight">
            GOVINDA AGRO
            <span className="block text-xl md:text-2xl font-semibold text-amber-300 mt-1">
              & WELDING WORKS
            </span>
          </h1>

          <h2 className="text-2xl font-bold text-amber-400 drop-shadow-[0_1px_4px_rgba(0,0,0,0.4)]">
            गोविंदा ॲग्रो व वेल्डिंग वर्क्स
          </h2>
        </motion.div>

        {/* Progress Spinner */}
        <motion.div
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          transition={{ delay: 0.9 }}
          className="my-10"
        >
          <div className="w-10 h-10 border-4 border-amber-400 border-t-transparent rounded-full animate-spin shadow-lg" />
        </motion.div>

        {/* Proprietor Footer */}
        <motion.div
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          transition={{ duration: 0.6, delay: 1.1 }}
          className="border-t border-white/10 pt-4 w-64"
        >
          <p className="text-xs uppercase tracking-widest text-zinc-400/80 mb-1">
            PROPRIETOR / प्रोप्रायटर
          </p>
          <p className="text-base font-semibold text-white">
            Manoj Champalal Lohar (Rathod)
          </p>
          <p className="text-sm text-amber-300">
            मनोज चंपालाल लोहार (राठोड)
          </p>
        </motion.div>
      </div>
    </div>
  );
};

export default SplashScreen;
