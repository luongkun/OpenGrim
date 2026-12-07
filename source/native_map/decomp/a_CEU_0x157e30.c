__int64 *__fastcall sub_46EF35C47E30(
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
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)())
{
  __int64 *result; // rax
  __int64 v28; // rdx
  __int64 v29; // rsi
  void *v30; // [rsp+108h] [rbp+20h] BYREF

  result = a2;
  v28 = *a3;
  if ( *a3 != 0 )
  {
    v29 = *result;
    if ( *result != 0 )
    {
      v30 = &unk_46EF43E2F007;
      a5 = &unk_46EF43E3C488;
      a6 = sub_46EF3719A0A0;
      a7 = &unk_46EF43E2E612;
      a8 = &unk_46EF43E3C494;
      a9 = sub_46EF3719A190;
      a10 = &unk_46EF43E3C49E;
      a11 = &unk_46EF43E2E564;
      a12 = sub_46EF3719A270;
      a13 = &unk_46EF43E2EF48;
      a14 = &unk_46EF43E2EF60;
      a15 = sub_46EF3719A370;
      a16 = &unk_46EF43E2EF75;
      a17 = &unk_46EF43E2E713;
      a18 = sub_46EF3719AE10;
      a19 = &unk_46EF43E2EF7E;
      a20 = &unk_46EF43E2EF90;
      a21 = sub_46EF3719B940;
      a22 = &unk_46EF43E3C4A1;
      a23 = &unk_46EF43E2FA91;
      a24 = sub_46EF3719C440;
      a25 = &unk_46EF43E3C4A4;
      a26 = &unk_46EF43E2E564;
      a27 = sub_46EF3719C540;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v29 + 1720LL))(
                            v29,
                            v28,
                            &v30,
                            8);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v29 + 1824LL))(v29);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v29 + 128LL))(v29);
      }
    }
  }
  return result;
}
