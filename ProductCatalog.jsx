import React, { useState } from 'react';
import { motion, AnimatePresence } from 'framer-motion';

const CATEGORIES = [
  { id: 'all', en: 'All Equipment', mr: 'सर्व अवजारे' },
  { id: 'trolley', en: 'Trolleys & Tankers', mr: 'ट्रॉली आणि टँकर' },
  { id: 'harvest', en: 'Sowing & Tillage', mr: 'पेरणी आणि नांगरणी' },
  { id: 'shutters', en: 'Shutters & Gates', mr: 'शटर आणि गेट्स' }
];

const PRODUCTS = [
  {
    id: 'p1',
    nameEn: 'Tractor Trolley / Heavy Dump Trailer',
    nameMr: 'हायड्रोलिक ट्रॅक्टर ट्रॉली',
    category: 'trolley',
    image: 'https://images.unsplash.com/photo-1594136979435-08e1ecf88a9c?auto=format&fit=crop&q=80&w=600',
    description: 'उच्च दर्जाचे चॅनेल व पत्रा वापरून बनवलेली अत्यंत मजबूत व टिकावू हायड्रोलिक ट्रॅक्टर ट्रॉली. शेती माल आणि अवजड माल वाहतुकीसाठी उत्तम.',
    hp: '35 - 65 HP',
    weight: '1,150 kg',
    price: 'मनोज लोहार यांच्याशी संपर्क साधा'
  },
  {
    id: 'p2',
    nameEn: 'Agricultural Water Tanker',
    nameMr: 'पाण्याचे टँकर (Agricultural Tanker)',
    category: 'trolley',
    image: 'https://images.unsplash.com/photo-1589923188900-85dae44af368?auto=format&fit=crop&q=80&w=600',
    description: 'शेती आणि पिण्याच्या पाण्याच्या सप्लायसाठी अतिशय खात्रीशिर पाण्याचे टँकर. गंजरोधक कोटिंग आणि दर्जेदार डबल-सील वेल्डिंग युनिट.',
    hp: '35 - 55 HP',
    weight: '950 kg',
    price: 'दर पत्रक मिळवा'
  },
  {
    id: 'p3',
    nameEn: 'Automatic Seed Drill / Sowing Machine',
    nameMr: 'स्वयंचलित पेरणी यंत्र',
    category: 'harvest',
    image: 'https://images.unsplash.com/photo-1595974482597-4b8da8879bc5?auto=format&fit=crop&q=80&w=600',
    description: 'धने, सोयाबीन व इतर बियाणे पेरण्यासाठी परफेक्ट यंत्र. धान्य व खते एकाच वेळी योग्य खोलीवर आणि अंतर ठेवून पेरण्यासाठी उत्तम.',
    hp: '35 - 45 HP',
    weight: '340 kg',
    price: 'उत्कृष्ट पेरणी अचूकता'
  },
  {
    id: 'p4',
    nameEn: 'Tractor Reversible / Disc Plough',
    nameMr: 'हायड्रोलिक पलटी नांगर',
    category: 'harvest',
    image: 'https://images.unsplash.com/photo-1500937386664-56d1dfef3854?auto=format&fit=crop&q=80&w=600',
    description: 'कठीण आणि काळ्या मातीच्या खोल नांगरणीसाठी बनवलेले अत्यंत मजबूत नांगर. जमिनीची सुपीकता व वायुवीजन सुधारण्यासाठी अत्यंत फायदेशीर.',
    hp: '35 - 55 HP',
    weight: '410 kg',
    price: 'कठीण जमिनीसाठी'
  }
];

const ProductCatalog = () => {
  const [activeCategory, setActiveCategory] = useState('all');
  const [searchQuery, setSearchQuery] = useState('');

  const filteredProducts = PRODUCTS.filter(p => {
    const matchesCategory = activeCategory === 'all' || p.category === activeCategory;
    const matchesSearch = p.nameMr.toLowerCase().includes(searchQuery.toLowerCase()) || 
                          p.nameEn.toLowerCase().includes(searchQuery.toLowerCase());
    return matchesCategory && matchesSearch;
  });

  return (
    <div className="bg-[#FAF9F6] min-h-screen py-12 px-4 md:px-8 font-sans text-neutral-800">
      {/* Container wrapper */}
      <div className="max-w-7xl mx-auto">
        <div className="text-center mb-12">
          <span className="text-sm font-bold tracking-widest text-[#B30000] uppercase block mb-2">गोविंदा ॲग्रो उत्पादने</span>
          <h2 className="text-3xl md:text-4xl font-extrabold text-[#4A0000] drop-shadow-sm mb-4">
            कृषी अवजारे आणि यंत्रसामग्री कॅटलॉग
          </h2>
          <div className="w-24 h-1 bg-[#D4AF37] mx-auto rounded-full" />
        </div>

        {/* Search Bar & Category Filters */}
        <div className="flex flex-col md:flex-row gap-6 justify-between items-center mb-10">
          <div className="relative w-full md:w-80">
            <input
              type="text"
              placeholder="अवजारे शोधा / Search products..."
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              className="w-full pl-10 pr-4 py-2.5 rounded-xl border border-neutral-200 focus:outline-none focus:ring-2 focus:ring-[#B30000] bg-white text-sm"
            />
            <svg
              className="absolute left-3 top-3 w-4 h-4 text-neutral-400"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
          </div>

          {/* Quick Filters */}
          <div className="flex flex-wrap gap-2 justify-center">
            {CATEGORIES.map(cat => (
              <button
                key={cat.id}
                onClick={() => setActiveCategory(cat.id)}
                className={`px-4 py-2 rounded-lg text-sm font-bold transition-all duration-200 ${
                  activeCategory === cat.id
                    ? 'bg-[#B30000] text-white shadow-md shadow-red-900/10'
                    : 'bg-white border border-neutral-200 text-neutral-600 hover:bg-neutral-50'
                }`}
              >
                {cat.mr}
              </button>
            ))}
          </div>
        </div>

        {/* Product Grid */}
        <motion.div layout className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
          <AnimatePresence mode="popLayout">
            {filteredProducts.map(product => (
              <motion.div
                layout
                initial={{ opacity: 0, y: 30 }}
                animate={{ opacity: 1, y: 0 }}
                exit={{ opacity: 0, scale: 0.9 }}
                transition={{ duration: 0.4 }}
                key={product.id}
                className="bg-white rounded-2xl overflow-hidden shadow-md border border-neutral-100 hover:shadow-xl transition-shadow duration-300 flex flex-col justify-between"
              >
                {/* Product Image representation */}
                <div className="relative h-52 bg-neutral-100 overflow-hidden">
                  <img
                    src={product.image}
                    alt={product.nameMr}
                    className="w-full h-full object-cover"
                  />
                  {/* Floating badge for required tractor power */}
                  <span className="absolute top-4 right-4 bg-[#4A0000] text-[#D4AF37] border border-[#D4AF37]/30 text-xs font-extrabold px-3 py-1.5 rounded-lg shadow-md">
                    ⚡ {product.hp}
                  </span>
                </div>

                {/* Card Content Body */}
                <div className="p-6 flex-grow flex flex-col justify-between">
                  <div className="mb-6">
                    <span className="text-xs font-bold text-[#D4AF37] tracking-wider uppercase mb-1 block">Tractor Implement</span>
                    <h3 className="text-xl font-bold text-[#4A0000] mb-2 leading-tight">
                      {product.nameMr}
                    </h3>
                    <p className="text-xs text-neutral-400 font-semibold mb-3">
                      {product.nameEn}
                    </p>
                    <p className="text-sm text-neutral-600 leading-relaxed">
                      {product.description}
                    </p>
                  </div>

                  {/* Pricing / Call Info section */}
                  <div className="space-y-4">
                    <div className="flex justify-between items-center pb-4 border-b border-neutral-100">
                      <div>
                        <span className="text-xs text-neutral-400 block font-semibold">वजन / Weight</span>
                        <span className="text-sm font-bold text-neutral-700">{product.weight}</span>
                      </div>
                      <div className="text-right">
                        <span className="text-xs text-neutral-400 block font-semibold">किंमत / Price</span>
                        <span className="text-sm font-bold text-[#B30000]">{product.price}</span>
                      </div>
                    </div>

                    {/* Quick WhatsApp Inquiry Action Button */}
                    <button
                      onClick={() => {
                        const text = `नमस्कार मनोज शेठ, मला ${product.nameMr} बद्दल माहिती हवी आहे.`;
                        window.open(`https://wa.me/919158726731?text=${encodeURIComponent(text)}`, '_blank');
                      }}
                      className="w-full py-2.5 flex items-center justify-center gap-2 rounded-xl bg-[#25D366] text-white hover:bg-[#20ba56] transition-colors font-bold text-sm shadow-md"
                    >
                      <svg className="w-5 h-5 fill-current" viewBox="0 0 24 24">
                        <path d="M.057 24l1.687-6.163c-1.041-1.804-1.588-3.849-1.587-5.946C.06 5.348 5.397.01 12.008.01c3.202.001 6.212 1.246 8.477 3.514 2.266 2.268 3.507 5.28 3.505 8.484-.004 6.657-5.34 11.997-11.953 11.997-2.005-.001-3.973-.502-5.724-1.457L0 24zm6.59-4.846c1.6.95 3.188 1.449 4.825 1.451 5.436 0 9.86-4.37 9.864-9.799.002-2.63-1.023-5.101-2.885-6.965C16.528 1.977 14.053.953 11.425.953 5.989.953 1.565 5.324 1.561 10.75c-.001 1.674.452 3.3 1.311 4.757l-.955 3.486 3.585-.94c1.52.83 3.103 1.251 4.646 1.251zm9.294-7.1c-.247-.124-1.461-.72-1.685-.802-.224-.082-.388-.124-.552.124-.164.248-.636.802-.78 1.031-.143.23-.285.258-.532.134-.247-.125-1.044-.384-1.988-1.229-.735-.656-1.232-1.466-1.376-1.714-.143-.248-.015-.381.109-.504.111-.11.247-.29.37-.435.124-.145.165-.248.248-.414.083-.166.04-.311-.02-.435-.06-.124-.551-1.327-.756-1.815-.2-.48-.403-.414-.552-.422-.143-.007-.307-.008-.472-.008-.164 0-.433.062-.659.311-.226.249-.863.844-.863 2.062 0 1.217.887 2.394.986 2.529.1.135 1.745 2.665 4.228 3.733.59.254 1.052.406 1.41.52.593.189 1.133.162 1.558.098.473-.07 1.461-.597 1.666-1.175.205-.578.205-1.073.143-1.175-.061-.102-.224-.164-.471-.289z" />
                      </svg>
                      <span>WhatsApp वर चौकशी करा</span>
                    </button>
                  </div>
                </div>
              </motion.div>
            ))}
          </AnimatePresence>
        </motion.div>
      </div>
    </div>
  );
};

export default ProductCatalog;
