-- insert default values

-- -- Inserting organizations
-- INSERT INTO organization (name) VALUES ('Nonyatech AB');
-- INSERT INTO organization (name) VALUES ('Xpertico AB');

-- Inserting organizations
INSERT INTO organization (name, vat) VALUES ('Nonyatech AB', '559116-7084');
INSERT INTO organization (name, vat) VALUES ('Xpertico AB',  '556656-8545');


-- Inserting some example roles
INSERT INTO role (name) VALUES ('Admin');
INSERT INTO role (name) VALUES ('Read-Only');
INSERT INTO role (name) VALUES ('Read/Write');
INSERT INTO role (name) VALUES ('Approver');


INSERT INTO public.invoice_user(name, org)
VALUES ('Dragan', 1);
INSERT INTO public.invoice_user(name, org)
VALUES ('Xpert', 2);

insert into public.issuer(org, invoice_user,companyname, vatnumber, name, address, zip, city, country, email,
                           phone, web, bankgiro, swish, clearingnummer, kontonummer, reference, is_active)
values (1, 1,'Nonyatech AB','559116-7084','Dragan Jonikic','Glasförgyllaren 70','24535', 'Staffanstorp','Sweden','dragan@nonyatech.com','+46(0)706643942','www.nonyatech.com','5015-3741','123 102 46 37','8313-9', '524 283 738-2','Dragan Jonikic',true);

insert into public.issuer(org, invoice_user,companyname, vatnumber, name, address, zip, city, country, email,
                          phone, web, bankgiro, swish, clearingnummer, kontonummer, reference, is_active)
values (2, 2,'Xpertico AB','559116-7084','Xpert Xpertico','Glasförgyllaren 70','24535', 'Staffanstorp','Sweden','xpert@xpertico.com','+46(0)706643942','www.xpertico.com','5015-3741','123 102 46 37','8313-9', '524 283 738-2','Xper Xpertico',true);



insert into customer(org,name, vat, address, address2, zip, city, state, country, reference, is_default)
values (1, 'Cyberway', '559465-6547', 'Malmö Dockan 23','', '225 64', 'Malmö','Skåne','Sverige','Dragan Jonikic', true );

insert into customer(org,name, vat, address, address2, zip, city, state, country, reference, is_default)
values (2, 'Formatika AB', '559217-0160','Västra skrävlingevägen 71 f','', '212 31', 'Malmö','Skåne','Sverige','Nada Nilsen', false );


insert into reference_user(name, email, org)
values ('Dragan Jonikic', 'dragan@nonyatech.com', 1);

insert into reference_user(name, email, org)
values ('David Möler', 'david@tri.com', 1);

-- insert into reference_user(name, email, org)
-- values ('Dragan Jonikic', 'dragan@nonyatech.com',1)

-- insert into customer (name, address, address2, zip, city, state, country, reference, is_default)
-- values ('Trafikvverket', 'Trafikvägen 34','', 34700, 'Vesterås','Vesterås','Sverige','Traffe Bengtsson', false );
--
-- insert into customer (name, address, address2, zip, city, state, country, reference, is_default)
-- values ('Handels Banken', 'Handelsvvägen 34','', 45200, 'Malmö','Malmö','Sverige','Handle Sigvardsson', true );

-- values (850, true, 1, '2024-06-20', 'Så fort slutkunden betalar');
-- insert into contract (rate, is_default, customer,  valid_from, payment_term)
-- insert into contract (rate, is_default, customer,  valid_from, payment_term, organization, reference)
-- values (800, true, 1, '2024-06-20', 'Så fort slutkunden betalar');


insert into  contract(customer, reference_user, org, rate, is_default, valid_from, completed, payment_term)
VALUES (1,1, 1, 800, false, '2023-06-27', '2023-12-26', 'Så fort slutkunden betalar');

insert into contract(customer, reference_user, org, rate, is_default, valid_from, completed, payment_term)
VALUES (1,1, 1, 850, false, '2024-01-01', '2024-07-26', 'Så fort slutkunden betalar');

insert into contract(customer, reference_user, org, rate, is_default, valid_from, completed, payment_term)
VALUES (1,2, 1, 850, true, '2024-02-01', '2024-08-26', '60 dagar');


insert into contract(customer, reference_user, org, rate, is_default, valid_from, completed, payment_term)
VALUES (2,1, 1, 850, true, '2024-02-16', '2025-08-26', '60 dagar');


-- insert into contract (rate, is_default, customer,  valid_from)
-- values (850, true, 2, '2024-05-01');
-- insert into contract (rate, is_default, customer,  valid_from)
-- values (800, true, 3, '2024-05-01');



-- insert into invoice (nbr, issuer, customer, due)
-- values (78, 1, '2024-05-31');

-- INSERT INTO invoice(nbr, issuer, customer, subtotal, vat, total)
-- VALUES (79, 1, 1, 174400, 43600, 218000);
--
-- INSERT INTO invoice_item(invoice,description, quantity, rate, total)
-- VALUES (1, 'IT Konsult', 160, 900, 144000);
-- INSERT INTO invoice_item(invoice, description, quantity, rate, total)
-- VALUES (1, 'Coaching', 16, 1900, 30400);


INSERT INTO public.user_settings(invoice_user,org, key, value)
VALUES (1, 1, 'DEFAULT_CUSTOMER',  '1');
INSERT INTO public.user_settings(invoice_user, org,key, value)
VALUES (1,1, 'ACTIVE_ISSUER',  '1');
INSERT INTO public.user_settings(invoice_user, org,key, value)
VALUES (1,1, 'DEFAULT_INVOICE_NBR',  '18264');
INSERT INTO public.user_settings(invoice_user, org,key, value)
VALUES (1,1, 'INVOICE_INITIATED',  'false');
INSERT INTO public.user_settings(invoice_user, org,key, value)
VALUES (1,1, 'ACTIVE_CUSTOMER',  'Cyberway');


INSERT INTO public.user_settings(invoice_user,org, key, value)
VALUES (2, 2, 'DEFAULT_CUSTOMER',  '2');
INSERT INTO public.user_settings(invoice_user, org,key, value)
VALUES (2,2, 'ACTIVE_ISSUER',  '2');
INSERT INTO public.user_settings(invoice_user, org,key, value)
VALUES (2,2, 'DEFAULT_INVOICE_NBR',  '11264');
INSERT INTO public.user_settings(invoice_user, org,key, value)
VALUES (2,2, 'INVOICE_INITIATED',  'false');
INSERT INTO public.user_settings(invoice_user, org,key, value)
VALUES (2,2, 'ACTIVE_CUSTOMER',  'Cyberway');


-- working hours
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'January', 21, 176);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'February', 20, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'March', 23, 160);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'April', 18, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'May', 21, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'June', 19, 144);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'July', 21, 184);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'August', 23, 176);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'September', 21, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'October', 22, 184);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'November', 22, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'December', 19, 144);


-- Inserting user-organization mappings
INSERT INTO user_organization_mapping (invoice_user, org, issuer, role) VALUES (1, 1, 1, 1); -- user1 is Admin in Company A
-- INSERT INTO user_organization_mapping (user_id, organization_id, issuer_id, role_id) VALUES (1, 2, 1, 3); -- user1 has Read/Write access in Company B
-- INSERT INTO user_organization_mapping (user_id, organization_id, issuer_id, role_id) VALUES (2, 2, 1, 4); -- user2 is an Approver in Company B


INSERT INTO invoice(nbr, org, issuer,invoice_user, customer,due, executed, subtotal, vat, total)
VALUES (18264, 1, 1, 1, 1,'2024-04-15','2024-03-15', 0, 0, 0);


INSERT INTO invoice(nbr, org, issuer,invoice_user, customer, due, executed, subtotal, vat, total)
VALUES (11264, 2, 2, 2, 2, '2023-04-15','2023-03-15', 0, 0, 0);
