__int64 *__fastcall sub_46EF35C40640(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)())
{
  __int64 *result; // rax
  __int64 v7; // rdx
  __int64 v8; // rsi
  void *v9; // [rsp+68h] [rbp+20h] BYREF

  result = a2;
  v7 = *a3;
  if ( *a3 != 0 )
  {
    v8 = *result;
    if ( *result != 0 )
    {
      v9 = &unk_46EF43E3B4B0;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF35DB1300;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v8 + 1720LL))(
                            v8,
                            v7,
                            &v9,
                            1);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v8 + 1824LL))(v8);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v8 + 128LL))(v8);
      }
    }
  }
  return result;
}
