------------------------------------------------------------------------------------------------------------------------
create schema logs;
------------------------------------------------------------------------------------------------------------------------
CREATE TABLE logs.service_owner (
	id uuid DEFAULT uuid_generate_v4() NOT NULL primary key,
	active boolean DEFAULT true NOT NULL,
    name text NOT NULL,
	created_at timestamptz DEFAULT CURRENT_TIMESTAMP NOT NULL,
	updated_at timestamptz
);
------------------------------------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION logs.f_before_update_service_owner()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
begin
	new.updated_at := CURRENT_TIMESTAMP;
    return new;
exception
    when others then
        raise exception '% %', SQLERRM, SQLSTATE;
end;
$function$
;
------------------------------------------------------------------------------------------------------------------------
create trigger t_before_update_service_owner before
update
    on
    logs.service_owner for each row execute function logs.f_before_update_service_owner();
------------------------------------------------------------------------------------------------------------------------
CREATE TABLE logs.domain_type (
	id uuid DEFAULT uuid_generate_v4() NOT NULL primary key,
	active boolean DEFAULT true NOT NULL,
    name text NOT NULL,
	created_at timestamptz DEFAULT CURRENT_TIMESTAMP NOT NULL,
	updated_at timestamptz
);
------------------------------------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION logs.f_before_update_domain_type()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
begin
	new.updated_at := CURRENT_TIMESTAMP;
    return new;
exception
    when others then
        raise exception '% %', SQLERRM, SQLSTATE;
end;
$function$
;
------------------------------------------------------------------------------------------------------------------------
create trigger t_before_update_domain_type before
update
    on
    logs.domain_type for each row execute function logs.f_before_update_domain_type();
------------------------------------------------------------------------------------------------------------------------
CREATE TYPE logs."log_actions" AS ENUM (
    'CREATE',
    'GET',
    'UPDATE',
    'DELETE');
------------------------------------------------------------------------------------------------------------------------
CREATE TABLE logs.logs (
	id uuid DEFAULT uuid_generate_v4() NOT NULL primary key,
	action logs."log_actions" not null,
	transaction_id uuid not null,
	service_id uuid not null references logs.service_owner(id),
    domain_type uuid not null reference logs.domain_type(id),
	domain_id uuid,
	user_id uuid not null,
	description text,
	exception_class text,
	error_code text,
	error_message text,
	error_details text,
	created_at timestamptz DEFAULT CURRENT_TIMESTAMP NOT NULL
);
------------------------------------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION logs.f_before_update_and_delete_log()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
begin
	raise exception 'This registry cannot be changed or deleted';
    return new;
exception
    when others then
        raise exception '% %', SQLERRM, SQLSTATE;
end;
$function$
;
------------------------------------------------------------------------------------------------------------------------
create trigger t_before_update_log before
update
    on
    logs.logs for each row execute function logs.f_before_update_and_delete_log();
------------------------------------------------------------------------------------------------------------------------
create trigger t_before_delete_log before
delete
    on
    logs.logs for each row execute function logs.f_before_update_and_delete_log();
------------------------------------------------------------------------------------------------------------------------