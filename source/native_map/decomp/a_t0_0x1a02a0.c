__int64 *__fastcall sub_46EF35C902A0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)())
{
  __int64 *result; // rax
  __int64 v13; // rdx
  __int64 v14; // rsi
  void *v15; // [rsp+98h] [rbp+20h] BYREF

  result = a2;
  v13 = *a3;
  if ( *a3 != 0 )
  {
    v14 = *result;
    if ( *result != 0 )
    {
      v15 = &unk_46EF43E2EDE8;
      a5 = &unk_46EF43E42242;
      a6 = sub_46EF404B4030;
      a7 = &unk_46EF43E2E227;
      a8 = &unk_46EF43E42242;
      a9 = sub_46EF404B4250;
      a10 = &unk_46EF43E2EDEE;
      a11 = &unk_46EF43E42242;
      a12 = sub_46EF404B4440;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v14 + 1720LL))(
                            v14,
                            v13,
                            &v15,
                            3);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v14 + 1824LL))(v14);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v14 + 128LL))(v14);
      }
    }
  }
  return result;
}
