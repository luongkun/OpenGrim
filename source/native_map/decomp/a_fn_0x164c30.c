__int64 *__fastcall sub_46EF35C54C30(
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
        void *a24,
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
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+308h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E3EAFB;
      a5 = &unk_46EF43E2E713;
      a6 = sub_46EF389F91F0;
      a7 = &unk_46EF43E3EB04;
      a8 = &unk_46EF43E2FA91;
      a9 = sub_46EF389F9BC0;
      a10 = &unk_46EF43E3EB0E;
      a11 = &unk_46EF43E2E64E;
      a12 = sub_46EF389FA1C0;
      a13 = &unk_46EF43E3EB19;
      a14 = &unk_46EF43E2EFBE;
      a15 = sub_46EF389FA360;
      a16 = &unk_46EF43E2EF48;
      a17 = &unk_46EF43E2EF60;
      a18 = sub_46EF389FA500;
      a19 = &unk_46EF43E2E8D8;
      a20 = &unk_46EF43E3EB30;
      a21 = sub_46EF389FA600;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E33140;
      a24 = &unk_46EF38A04DE0;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2EC80;
      a27 = sub_46EF38A04DF0;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2ECA0;
      a30 = sub_46EF38A05580;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2ECC0;
      a33 = sub_46EF38A07280;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2ECF0;
      a36 = sub_46EF38A07380;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E4C0;
      a39 = sub_46EF38A07EC0;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E591;
      a42 = sub_46EF38A09070;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E597;
      a45 = sub_46EF38A0B350;
      a46 = &unk_46EF43E2E242;
      a47 = &unk_46EF43E2E5A0;
      a48 = sub_46EF38A0B420;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E2E4C0;
      a51 = sub_46EF38A0C020;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E238;
      a54 = sub_46EF38A0D290;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E23E;
      a57 = sub_46EF38A0E150;
      a58 = &unk_46EF43E2E242;
      a59 = &unk_46EF43E2E250;
      a60 = sub_46EF38A0ECB0;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E270;
      a63 = sub_46EF38A0F490;
      a64 = &unk_46EF43E2E242;
      STACK[0x4F0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x4F8] = (unsigned __int64)sub_46EF38A0F910;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x508] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x510] = (unsigned __int64)sub_46EF38A0FCF0;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x528] = (unsigned __int64)sub_46EF38A11CD0;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x540] = (unsigned __int64)sub_46EF38A12450;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x558] = (unsigned __int64)sub_46EF38A128B0;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x570] = (unsigned __int64)sub_46EF38A15DD0;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x588] = (unsigned __int64)sub_46EF38A17BE0;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5A0] = (unsigned __int64)sub_46EF38A18260;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E3EB60;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x5B8] = (unsigned __int64)sub_46EF38A19410;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            29);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
