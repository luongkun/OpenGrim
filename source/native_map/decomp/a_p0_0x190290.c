__int64 *__fastcall sub_46EF35C80290(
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
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)())
{
  __int64 *result; // rax
  __int64 v22; // rdx
  __int64 v23; // rsi
  void *v24; // [rsp+D8h] [rbp+20h] BYREF

  result = a2;
  v22 = *a3;
  if ( *a3 != 0 )
  {
    v23 = *result;
    if ( *result != 0 )
    {
      v24 = &unk_46EF43E2F33C;
      a5 = &unk_46EF43E2E690;
      a6 = sub_46EF3E736F60;
      a7 = &unk_46EF43E2F3A1;
      a8 = &unk_46EF43E2E900;
      a9 = sub_46EF3E737D70;
      a10 = &unk_46EF43E2E56E;
      a11 = &unk_46EF43E404C0;
      a12 = sub_46EF3E738000;
      a13 = &unk_46EF43E2F007;
      a14 = &unk_46EF43E404F0;
      a15 = sub_46EF3E7381E0;
      a16 = &unk_46EF43E2F342;
      a17 = &unk_46EF43E2F110;
      a18 = sub_46EF3E7383B0;
      a19 = &unk_46EF43E40661;
      a20 = &unk_46EF43E2E690;
      a21 = sub_46EF3E738570;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v23 + 1720LL))(
                            v23,
                            v22,
                            &v24,
                            6);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v23 + 1824LL))(v23);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v23 + 128LL))(v23);
      }
    }
  }
  return result;
}
