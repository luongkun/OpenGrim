__int64 *__fastcall sub_46EF35BFEA90(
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
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)())
{
  __int64 *result; // rax
  __int64 v25; // rdx
  __int64 v26; // rsi
  void *v27; // [rsp+F8h] [rbp+20h] BYREF

  result = a2;
  v25 = *a3;
  if ( *a3 != 0 )
  {
    v26 = *result;
    if ( *result != 0 )
    {
      v27 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF3BD7CE10;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF3BD7D9E0;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF3BD7E600;
      a13 = &unk_46EF43E33352;
      a14 = &unk_46EF43E2E564;
      a15 = sub_46EF3BD7F2A0;
      a16 = &unk_46EF43E33355;
      a17 = &unk_46EF43E31DB0;
      a18 = sub_46EF3BD7F3A0;
      a19 = &unk_46EF43E33358;
      a20 = &unk_46EF43E2E713;
      a21 = sub_46EF3BD7F4A0;
      a22 = &unk_46EF43E3335B;
      a23 = &unk_46EF43E2E713;
      a24 = sub_46EF3BD7F5A0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v26 + 1720LL))(
                            v26,
                            v25,
                            &v27,
                            7);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v26 + 1824LL))(v26);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v26 + 128LL))(v26);
      }
    }
  }
  return result;
}
