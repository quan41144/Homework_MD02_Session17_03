create table books(
	id serial primary key,
	title varchar(255) not null,
	author varchar(255) not null,
	published_year int not null,
	price decimal(10, 2) not null
);

create or replace function add_book(
	p_title varchar,
	p_author varchar,
	p_published_year int,
	p_price decimal
)
returns boolean
language plpgsql
as $$
begin
	if exists (select 1 from books where title = p_title and author = p_author) then
		return false;
	end if;
	insert into books(title, author, published_year, price) values (
		p_title, p_author, p_published_year, p_price
	);
	return true;
end;
$$;

create or replace procedure update_book(
	p_id int,
	p_title varchar,
	p_author varchar,
	p_published_year int,
	p_price decimal
)
language plpgsql
as $$
begin
	update books set title = p_title, author = p_author, published_year = p_published_year, price = p_price
	where id = p_id;
	if not found then
		raise notice 'Không tồn tại id %', p_id;
	else
		raise notice 'Đã cập nhật thông tin sách id %', p_id;
	end if;
end;
$$;

create or replace procedure delete_book(
	p_id int
)
language plpgsql
as $$
begin
	delete from books where id = p_id;
	if not found then
		raise notice 'Không tồn tại id %', p_id;
	else
		raise notice 'Đã xóa sách id % thành công', p_id;
	end if;
end;
$$;

create or replace function find_books_by_author(
	p_author varchar
)
returns table (
	id int,
	title varchar,
	author varchar,
	published_year int,
	price decimal
)
language plpgsql
as $$
begin
	return query select * from books b where b.author ilike '%' || p_author || '%';
end;
$$;

create or replace function list_all_books()
returns table (
	id int,
	title varchar,
	author varchar,
	published_year int,
	price decimal
)
language plpgsql
as $$
begin
	return query select * from books b order by b.id;
end;
$$;