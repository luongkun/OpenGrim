__int64 *__fastcall sub_46EF35C14670(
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
      v48 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF3D2B8120;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF3D2B92F0;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF3D2BA560;
      a13 = &unk_46EF43E359B2;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF3D2BB7D0;
      a16 = &unk_46EF43E359B5;
      a17 = &unk_46EF43E2E713;
      a18 = sub_46EF3D2BB8D0;
      a19 = &unk_46EF43E359B8;
      a20 = &unk_46EF43E32010;
      a21 = sub_46EF3D2BB9D0;
      a22 = &unk_46EF43E359BB;
      a23 = &unk_46EF43E2EF60;
      a24 = sub_46EF3D2BBAD0;
      a25 = &unk_46EF43E359BE;
      a26 = &unk_46EF43E31C24;
      a27 = sub_46EF3D2BBBD0;
      a28 = &unk_46EF43E359C1;
      a29 = &unk_46EF43E2E564;
      a30 = sub_46EF3D2BBCD0;
      a31 = &unk_46EF43E359C4;
      a32 = &unk_46EF43E2E713;
      a33 = sub_46EF3D2BBDD0;
      a34 = &unk_46EF43E359C7;
      a35 = &unk_46EF43E2E564;
      a36 = sub_46EF3D2BBED0;
      a37 = &unk_46EF43E359CA;
      a38 = &unk_46EF43E2E564;
      a39 = sub_46EF3D2BBFD0;
      a40 = &unk_46EF43E359CD;
      a41 = &unk_46EF43E2E713;
      a42 = sub_46EF3D2BC0D0;
      a43 = &unk_46EF43E359D0;
      a44 = &unk_46EF43E2E564;
      a45 = sub_46EF3D2BC1D0;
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
