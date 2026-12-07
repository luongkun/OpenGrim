__int64 *__fastcall sub_46EF35C42F50(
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
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)())
{
  __int64 *result; // rax
  __int64 v46; // rdx
  __int64 v47; // rsi
  void *v48; // [rsp+198h] [rbp+20h] BYREF

  result = a2;
  v46 = *a3;
  if ( *a3 != 0 )
  {
    v47 = *result;
    if ( *result != 0 )
    {
      v48 = &unk_46EF43E2E1FF;
      a5 = &unk_46EF43E3B9F2;
      a6 = sub_46EF3719E8D0;
      a7 = &unk_46EF43E2EF48;
      a8 = &unk_46EF43E2EF60;
      a9 = sub_46EF3719E9B0;
      a10 = &unk_46EF43E2EF75;
      a11 = &unk_46EF43E2E713;
      a12 = sub_46EF3719FA40;
      a13 = &unk_46EF43E2EF7E;
      a14 = &unk_46EF43E2EF90;
      a15 = sub_46EF371A0B70;
      a16 = &unk_46EF43E3BA01;
      a17 = &unk_46EF43E312A7;
      a18 = sub_46EF371A1CA0;
      a19 = &unk_46EF43E3BA04;
      a20 = &unk_46EF43E2EFF2;
      a21 = sub_46EF371A1DA0;
      a22 = &unk_46EF43E3BA07;
      a23 = &unk_46EF43E2EFA9;
      a24 = sub_46EF371A1EA0;
      a25 = &unk_46EF43E3BA0A;
      a26 = &unk_46EF43E3BA0D;
      a27 = sub_46EF371A1FA0;
      a28 = &unk_46EF43E3BA17;
      a29 = &unk_46EF43E2E64E;
      a30 = sub_46EF371A20A0;
      a31 = &unk_46EF43E3BA1A;
      a32 = &unk_46EF43E2E64E;
      a33 = sub_46EF371A21B0;
      a34 = &unk_46EF43E3BA1D;
      a35 = &unk_46EF43E2E564;
      a36 = sub_46EF371A22C0;
      a37 = &unk_46EF43E3BA20;
      a38 = &unk_46EF43E2E64E;
      a39 = sub_46EF371A23C0;
      a40 = &unk_46EF43E3BA23;
      a41 = &unk_46EF43E2E64E;
      a42 = sub_46EF371A24D0;
      a43 = &unk_46EF43E3BA26;
      a44 = &unk_46EF43E2E564;
      a45 = sub_46EF371A25E0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v47 + 1720LL))(
                            v47,
                            v46,
                            &v48,
                            14);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v47 + 1824LL))(v47);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v47 + 128LL))(v47);
      }
    }
  }
  return result;
}
