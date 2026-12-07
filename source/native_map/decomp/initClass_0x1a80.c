// bad sp value at call has been detected, the output may be wrong!
__int64 __fastcall sub_46EF35AF1A80(
        __int64 a1,
        __int64 a2,
        __int64 a3,
        __int64 a4,
        __int64 a5,
        __int64 a6,
        __int64 a7,
        __int64 a8,
        __int64 a9,
        __int64 a10,
        __int64 a11,
        __int64 a12,
        __int64 a13,
        __int64 a14,
        __int64 a15,
        __int64 a16,
        __int64 a17)
{
  __int64 v19; // rbx
  __int128 *v20; // r14
  __int64 v21; // r8
  __int64 v22; // rcx
  unsigned __int64 v23; // rdx
  __int64 result; // rax
  __int64 v25; // rcx
  _QWORD *v26; // rdx
  __int64 v27; // r12
  _QWORD *v28; // r15
  _QWORD *v29; // r13
  _QWORD *v30; // rdx
  __int64 v31; // rcx
  __int64 v32; // rcx
  __int64 v33; // rax
  __int128 v34; // [rsp+30h] [rbp-50h]
  __int128 v35; // [rsp+40h] [rbp-40h]
  __int64 v36; // [rsp+50h] [rbp-30h] BYREF
  __int64 v37; // [rsp+58h] [rbp-28h] BYREF
  __int128 v38; // [rsp+60h] [rbp-20h] BYREF
  __int128 v39; // [rsp+70h] [rbp-10h]
  unsigned __int64 v40; // [rsp+80h] [rbp+0h]
  char v41; // [rsp+8Fh] [rbp+Fh]
  __int64 v42; // [rsp+90h] [rbp+10h]

  v42 = -2;
  sub_46EF4360EAE0(&a6, a1, a3, (char *)&a17 + 7);
  v38 = v34;
  v39 = v35;
  if ( a1 == 0 || a3 == 0 || v41 == 0 )
  {
    result = *((_QWORD *)&v39 + 1);
    if ( *((_QWORD *)&v39 + 1) < 0x10u )
      return result;
    goto LABEL_29;
  }
  sub_46EF35AF19F0();
  v19 = v39;
  if ( *((_QWORD *)&v39 + 1) >= 0x10u )
  {
    v20 = (__int128 *)v38;
    if ( (_QWORD)v39 != 0 )
      goto LABEL_6;
LABEL_12:
    v23 = 0xCBF29CE484222325uLL;
    goto LABEL_13;
  }
  v20 = &v38;
  if ( (_QWORD)v39 == 0 )
    goto LABEL_12;
LABEL_6:
  v21 = 0xCBF29CE484222325uLL;
  v22 = 0;
  do
  {
    v21 = 0x100000001B3LL * (v21 ^ *((unsigned __int8 *)v20 + v22++));
    v23 = v21;
  }
  while ( (_QWORD)v39 != v22 );
LABEL_13:
  v25 = qword_46EF43E2CFB0 & v23;
  v26 = *(_QWORD **)(qword_46EF43E2CF98 + 16 * (qword_46EF43E2CFB0 & v23) + 8);
  v27 = qword_46EF43E2CF88;
  if ( v26 == (_QWORD *)qword_46EF43E2CF88 )
  {
    result = *((_QWORD *)&v39 + 1);
    if ( *((_QWORD *)&v39 + 1) < 0x10u )
      return result;
    goto LABEL_29;
  }
  v40 = *((_QWORD *)&v39 + 1);
  v28 = *(_QWORD **)(qword_46EF43E2CF98 + 16 * v25);
  v29 = v26;
  if ( v26[5] >= 0x10u )
    goto LABEL_17;
LABEL_15:
  v30 = v29 + 2;
  if ( v19 != v29[4] )
    goto LABEL_20;
LABEL_18:
  if ( v19 != 0
    && (unsigned int)((__int64 (__fastcall *)(__int128 *, _QWORD *, __int64))unk_46EF43B5EF90)(v20, v30, v19) != 0 )
  {
LABEL_20:
    while ( v29 != v28 )
    {
      v29 = (_QWORD *)v29[1];
      if ( v29[5] < 0x10u )
        goto LABEL_15;
LABEL_17:
      v30 = (_QWORD *)v29[2];
      if ( v19 == v29[4] )
        goto LABEL_18;
    }
  }
  else if ( v29 != nullptr )
  {
    if ( v29 == (_QWORD *)v27 )
    {
      result = v40;
      if ( v40 < 0x10 )
        return result;
    }
    else
    {
      v36 = a3;
      v37 = a1;
      v31 = v29[13];
      if ( v31 == 0 )
        goto LABEL_40;
      (*(void (__fastcall **)(__int64, __int64 *, __int64 *))(*(_QWORD *)v31 + 16LL))(v31, &v37, &v36);
      result = v40;
      if ( v40 < 0x10 )
        return result;
    }
LABEL_29:
    if ( (unsigned __int64)(result + 1) < 0x1000 )
    {
      v33 = result + 1;
      v32 = v38;
      return ((__int64 (__fastcall *)(__int64, __int64))unk_46EF4398E6C0)(v32, v33);
    }
    v32 = *(_QWORD *)(v38 - 8);
    if ( (unsigned __int64)(v38 - 8 - v32) < 0x20 )
    {
      v33 = result + 40;
      return ((__int64 (__fastcall *)(__int64, __int64))unk_46EF4398E6C0)(v32, v33);
    }
    sub_46EF43B3873C(0, 0, 0, 0);
LABEL_40:
    sub_46EF4398B468(v31, v30);
    __debugbreak();
  }
  result = v40;
  if ( v40 >= 0x10 )
    goto LABEL_29;
  return result;
}
