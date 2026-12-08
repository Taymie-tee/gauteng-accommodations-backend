INSERT INTO site_page (slug, title, summary, body, updated_at, updated_by) VALUES
(
  'privacy',
  'Privacy Notice',
  'Your privacy matters when you explore accommodation or contact Gauteng Accommodations.',
  '[{"title":"Using this website","paragraphs":["You can browse the listings without creating an account. The accommodation form is currently a demonstration: it does not send or save applications. Please do not enter real personal or identity information into it."]},{"title":"When you contact us","paragraphs":["If you call or message us, you choose what information to share. Your contact details and enquiry may be visible to the person receiving them and to the service you use. Please avoid sending identity documents, financial details or other sensitive information until you have confirmed a suitable way to share them."]},{"title":"Maps and other services","paragraphs":["Maps, WhatsApp, social media and other linked services are operated by third parties. Embedded maps may receive technical information when they load, and those providers have their own privacy practices. The hosting provider may also process technical request logs."]},{"title":"Your information and questions","paragraphs":["You can contact us with a question about personal information you have shared with us, including a request to access or correct it. Rights and procedures under the Protection of Personal Information Act (POPIA) may apply. You may also contact the Information Regulator about a privacy concern."]}]',
  CURRENT_TIMESTAMP(6),
  'seed'
),
(
  'terms',
  'Terms of Use',
  'These terms explain what to expect when using Gauteng Accommodations to explore places to live.',
  '[{"title":"Using the site","paragraphs":["You may use this website to explore accommodation and make enquiries. Please use it lawfully, respect other users, and do not interfere with the site or attempt unauthorised access."]},{"title":"Listings and enquiries","paragraphs":["Listings are provided to help you compare options. Details shown on this prototype may be illustrative or unverified. Confirm availability, pricing, funding eligibility and all other important details directly with the authorised provider."]},{"title":"Applications and agreements","paragraphs":["The current application form does not submit or save information. Browsing, contacting us or completing that form does not reserve a room, guarantee approval or create a lease. Any rental arrangement must be confirmed separately in writing."]},{"title":"Links to other services","paragraphs":["Maps, WhatsApp and social platforms are provided for convenience and are governed by their own terms. Their availability and content are outside the control of this website."]}]',
  CURRENT_TIMESTAMP(6),
  'seed'
),
(
  'listings',
  'Listing Disclaimer',
  'Use these listings as a starting point for your accommodation search, and confirm the details before making a decision.',
  '[{"title":"About the information shown","paragraphs":["Property descriptions, photographs, room records, prices, availability, amenities and funding labels on this prototype may be illustrative or unverified. Some room records are generated and do not establish that individual rooms are available."]},{"title":"Locations and nearby places","paragraphs":["A map may show the general neighbourhood when an exact address is not available. Map results and nearby places are supplied by a third party and should not be treated as confirmation of a property location or travel distance."]},{"title":"Before you commit","paragraphs":["Confirm the address, room type, current rent, deposit, other charges, amenities, availability and any NSFAS eligibility with the authorised provider. Inspect the accommodation and read the written agreement before committing or paying."]},{"title":"No reservation","paragraphs":["A listing or enquiry does not guarantee availability, approval or a lease. Confirm payment instructions and the identity and authority of the recipient before sending money."]}]',
  CURRENT_TIMESTAMP(6),
  'seed'
);

UPDATE property SET
  address = '154 Loftus Street, Arcadia, Pretoria',
  neighborhood = 'Arcadia',
  description = 'Clean and comfortable accommodation in Arcadia.',
  funding_type = 'NSFAS',
  room_type = 'Single Room',
  room_count = 42,
  rent_single = 2500,
  rent_shared = 2350,
  furniture = 'Available',
  lease_info = '12 months flexible',
  amenities = 'WiFi,Furnished,Parking',
  updated_at = CURRENT_TIMESTAMP(6)
WHERE id = 'hatfield-001';

UPDATE property SET
  address = '45 Lynnwood Road, Hatfield, Pretoria',
  neighborhood = 'Hatfield',
  description = 'Spacious shared room in a secure complex. Walking distance to shops and campus.',
  funding_type = 'NSFAS',
  room_type = 'Shared Room',
  room_count = 28,
  rent_single = 2500,
  rent_shared = 2350,
  furniture = 'Partial',
  lease_info = '6-12 months',
  amenities = 'WiFi,Secured Complex,Parking',
  updated_at = CURRENT_TIMESTAMP(6)
WHERE id = 'hatfield-002';

UPDATE property SET
  address = '123 Esselen Street, Sunnyside, Pretoria',
  neighborhood = 'Sunnyside',
  description = 'Convenient Sunnyside location for students and young professionals.',
  funding_type = 'Self Funded',
  room_type = 'Single Room',
  room_count = 18,
  rent_single = 2500,
  rent_shared = 2350,
  furniture = 'Available',
  lease_info = '12 months',
  amenities = 'WiFi,Furnished,Utilities Included',
  updated_at = CURRENT_TIMESTAMP(6)
WHERE id = 'pretoria-001';

UPDATE property SET updated_at = CURRENT_TIMESTAMP(6) WHERE updated_at IS NULL;
