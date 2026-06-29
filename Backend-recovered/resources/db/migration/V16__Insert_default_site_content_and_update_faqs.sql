-- Insert default site content as a JSON map
INSERT IGNORE INTO booking_config (config_key, config_value, description) VALUES (
  'site_content',
  '{"hero.subtitle":"Launching Spring 2026, Jurassic Living Jewels becomes the first luxury destination in North America for guided trophy Arapaima fishing. Experience record-class catches in a private Florida fishery built for elite anglers.","about.description":"Jurassic Living Jewels offers a private, luxury freshwater fishing experience in Arcadia, Florida. It is designed for anglers who want trophy catches and world-class service.","about.experienceTitle":"Experience the Pinnacle of Luxury Fishing","about.experienceDescription":"Our private fishery offers the most exclusive Arapaima fishing in North America. Guests receive premium hospitality and expert guidance.","about.trophyWaters":"Target Arapaima up to 250 pounds. These private lakes are managed to produce record-class catches.","about.expertGuides":"All trips are led by expert guides. They understand Arapaima behavior and advanced trophy fishing techniques.","about.primeLocation":"We are located in Arcadia, Florida. This area is one of the best freshwater fishing regions in the United States.","about.luxuryExperience":"Guests receive premium equipment, gourmet meals, and full service during their visit.","pricing.description":"Our private fishery offers the most exclusive Arapaima fishing in North America. Guests receive premium hospitality and expert guidance.","pricing.standard.fishWeight":"Target fish up to 100 lbs","pricing.standard.features":"Target fish up to 100 lbs\nExpert guide included\nPremium gear (fly or conventional)\nGourmet lunch + drinks","pricing.trophy.fishWeight":"Target Arapaima up to 250 lbs","pricing.trophy.features":"Target Arapaima up to 250 lbs\nIncludes everything from Standard Package\nAccess to larger trophy fish","pricing.deposit.main":"A $350 deposit per angler is required to book a date.","pricing.deposit.capacity":"We allow 2 individual anglers per day. Up to 4 anglers for group bookings. Larger groups must contact us.","pricing.deposit.policy":"Deposits can be moved to a new date, but deposits are not refundable. No refunds for unused services, cancellations, early departures, or unexpected issues."}',
  'Editable website text content displayed on the public site'
);

-- Update existing FAQ entries with refreshed text
UPDATE faq SET question = 'What Should I Wear?',
  answer = 'Wear light clothing for warm weather. Photos may require stepping into shallow water, so clothes may get wet. Rubber ankle boots are recommended. Loaner boots are available.'
WHERE display_order = 2;

UPDATE faq SET question = 'Do You Provide Gear?',
  answer = 'Yes, all rods, tackle, and equipment are included. Guests may bring their own gear if they want.'
WHERE display_order = 3;

UPDATE faq SET question = 'Can I Bring a Non-Fishing Guest?',
  answer = 'Yes. One non-fishing guest per angler may attend for $150. Includes property access, lunch, and drinks.'
WHERE display_order = 4;

UPDATE faq SET question = 'What Time Should I Arrive?',
  answer = 'Arrive at 8:00 AM or a few minutes earlier. Your guide will be ready when you check in.'
WHERE display_order = 5;

UPDATE faq SET question = 'Closest Airport',
  answer = 'Closest airport: Punta Gorda (PGD) – 30 minutes away. Other airports (1–1.5 hours): Fort Myers (RSW), Sarasota–Bradenton (SRQ), Lakeland (LAL), St. Pete–Clearwater (PIE).'
WHERE display_order = 6;

UPDATE faq SET question = 'Where Should I Stay?',
  answer = 'We recommend Sunseeker Resort in Punta Gorda.'
WHERE display_order = 7;

UPDATE faq SET question = 'Other Activities',
  answer = 'Nearby options include trophy alligator hunts and world-class inshore/offshore fishing. We work with trusted local guides.'
WHERE display_order = 8;

-- Remove the old "Where are you located?" FAQ (display_order = 1) since location info is now in the About section
DELETE FROM faq WHERE display_order = 1;

-- Reorder remaining FAQs starting from 1
UPDATE faq SET display_order = display_order - 1 WHERE display_order > 1;
