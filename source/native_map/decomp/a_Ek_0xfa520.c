__int64 *__fastcall sub_46EF35BEA520(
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
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)())
{
  __int64 *result; // rax
  __int64 v37; // rdx
  __int64 v38; // rsi
  void *v39; // [rsp+158h] [rbp+20h] BYREF

  result = a2;
  v37 = *a3;
  if ( *a3 != 0 )
  {
    v38 = *result;
    if ( *result != 0 )
    {
      v39 = &unk_46EF43E2E717;
      a5 = &unk_46EF43E30792;
      a6 = sub_46EF38577790;
      a7 = &unk_46EF43E2E8A2;
      a8 = &unk_46EF43E3079C;
      a9 = sub_46EF38577B90;
      a10 = &unk_46EF43E2EF48;
      a11 = &unk_46EF43E2EF60;
      a12 = sub_46EF38577DA0;
      a13 = &unk_46EF43E2EF75;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF385789B0;
      a16 = &unk_46EF43E2EF7E;
      a17 = &unk_46EF43E2EF90;
      a18 = sub_46EF38579640;
      a19 = &unk_46EF43E307A9;
      a20 = &unk_46EF43E2EFBE;
      a21 = sub_46EF3857A320;
      a22 = &unk_46EF43E307AC;
      a23 = &unk_46EF43E2EFBE;
      a24 = sub_46EF3857A430;
      a25 = &unk_46EF43E307AF;
      a26 = &unk_46EF43E2EFBE;
      a27 = sub_46EF3857A540;
      a28 = &unk_46EF43E307B2;
      a29 = &unk_46EF43E2EFBE;
      a30 = sub_46EF3857A650;
      a31 = &unk_46EF43E307B5;
      a32 = &unk_46EF43E2EFBE;
      a33 = sub_46EF3857A760;
      a34 = &unk_46EF43E307C0;
      a35 = &unk_46EF43E2E23E;
      a36 = sub_46EF3857A870;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v38 + 1720LL))(
                            v38,
                            v37,
                            &v39,
                            11);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v38 + 1824LL))(v38);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v38 + 128LL))(v38);
      }
    }
  }
  return result;
}
