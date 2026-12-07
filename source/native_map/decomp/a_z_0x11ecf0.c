__int64 *__fastcall sub_46EF35C0ECF0(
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
      v30 = &unk_46EF43E35072;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF430615A0;
      a7 = &unk_46EF43E35075;
      a8 = &unk_46EF43E2EF60;
      a9 = sub_46EF430618A0;
      a10 = &unk_46EF43E2EF48;
      a11 = &unk_46EF43E2EF60;
      a12 = sub_46EF43061B70;
      a13 = &unk_46EF43E2EF75;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF43062690;
      a16 = &unk_46EF43E2EF7E;
      a17 = &unk_46EF43E2EF90;
      a18 = sub_46EF43063270;
      a19 = &unk_46EF43E35078;
      a20 = &unk_46EF43E2FA91;
      a21 = sub_46EF43063EC0;
      a22 = &unk_46EF43E3507B;
      a23 = &unk_46EF43E2E713;
      a24 = sub_46EF43063FC0;
      a25 = &unk_46EF43E35080;
      a26 = &unk_46EF43E2E23E;
      a27 = sub_46EF430640C0;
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
