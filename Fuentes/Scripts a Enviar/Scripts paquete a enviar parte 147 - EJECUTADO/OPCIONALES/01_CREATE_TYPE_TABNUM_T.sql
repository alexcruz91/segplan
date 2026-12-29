create or replace type SPDD.tabnum_t as table of number
/


create or replace function SPDD.tabnum (
       p_str in varchar2,
       p_sep in varchar2 default ','
       )
   return tabnum_t
   is
       l_str long := p_str || p_sep;
      l_tabnum tabnum_t := tabnum_t();
   begin
       while l_str is not null loop
           l_tabnum.extend(1);
           l_tabnum(l_tabnum.count) := rtrim(substr(
                   l_str,1,instr(l_str,p_sep)),p_sep);
          l_str := substr(l_str,instr(l_str,p_sep)+1);
       end loop;
       return l_tabnum;
   end;
/