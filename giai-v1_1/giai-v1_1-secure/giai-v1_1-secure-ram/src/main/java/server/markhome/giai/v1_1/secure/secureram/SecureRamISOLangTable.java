
// Description: Java 25 in-memory RAM DbIO implementation for ISOLang.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.secure.secureram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	SecureRamISOLangTable in-memory RAM DbIO implementation
 *	for ISOLang.
 */
public class SecureRamISOLangTable
	implements ISecureISOLangTable
{
	private ISecureSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				SecureBuffISOLang > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				SecureBuffISOLang >();
	private Map< SecureBuffISOLangByCode3IdxKey,
			SecureBuffISOLang > dictByCode3Idx
		= new HashMap< SecureBuffISOLangByCode3IdxKey,
			SecureBuffISOLang >();
	private Map< SecureBuffISOLangByCode2IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffISOLang >> dictByCode2Idx
		= new HashMap< SecureBuffISOLangByCode2IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffISOLang >>();

	public SecureRamISOLangTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffISOLang ensureRec(ISecureISOLang rec) {
		return (((SecureBuffISOLangFactoryService)(schema.getSecureBuffFactory().getFactoryISOLang())).ensureRec(rec));
	}

	@Override
	public ISecureISOLang createISOLang( ISecureAuthorization Authorization,
		ISecureISOLang iBuff )
	{
		final String S_ProcName = "createISOLang";
		
		SecureBuffISOLang Buff = (SecureBuffISOLang)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextISOLangIdGen();
		Buff.setRequiredISOLangId( pkey );
		SecureBuffISOLangByCode3IdxKey keyCode3Idx = (SecureBuffISOLangByCode3IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode3IdxKey();
		keyCode3Idx.setRequiredISO6392Code( Buff.getRequiredISO6392Code() );

		SecureBuffISOLangByCode2IdxKey keyCode2Idx = (SecureBuffISOLangByCode2IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode2IdxKey();
		keyCode2Idx.setOptionalISO6391Code( Buff.getOptionalISO6391Code() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByCode3Idx.containsKey( keyCode3Idx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ISOLang6392Idx",
				"ISOLang6392Idx",
				keyCode3Idx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByCode3Idx.put( keyCode3Idx, Buff );

		Map< $implCommaIJavaOptAtomType$, SecureBuffISOLang > subdictCode2Idx;
		if( dictByCode2Idx.containsKey( keyCode2Idx ) ) {
			subdictCode2Idx = dictByCode2Idx.get( keyCode2Idx );
		}
		else {
			subdictCode2Idx = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffISOLang >();
			dictByCode2Idx.put( keyCode2Idx, subdictCode2Idx );
		}
		subdictCode2Idx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureISOLang.CLASS_CODE) {
				SecureBuffISOLang retbuff = ((SecureBuffISOLang)(schema.getSecureBuffFactory().getFactoryISOLang().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureISOLang readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamISOLang.readDerived";
		ISecureISOLang buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOLang lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamISOLang.lockDerived";
		ISecureISOLang buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOLang[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamISOLang.readAllDerived";
		ISecureISOLang[] retList = new ISecureISOLang[ dictByPKey.values().size() ];
		Iterator< SecureBuffISOLang > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureISOLang readDerivedByCode3Idx( ISecureAuthorization Authorization,
		String ISO6392Code )
	{
		final String S_ProcName = "SecureRamISOLang.readDerivedByCode3Idx";
		SecureBuffISOLangByCode3IdxKey key = (SecureBuffISOLangByCode3IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode3IdxKey();

		key.setRequiredISO6392Code( ISO6392Code );
		ISecureISOLang buff;
		if( dictByCode3Idx.containsKey( key ) ) {
			buff = dictByCode3Idx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOLang[] readDerivedByCode2Idx( ISecureAuthorization Authorization,
		String ISO6391Code )
	{
		final String S_ProcName = "SecureRamISOLang.readDerivedByCode2Idx";
		SecureBuffISOLangByCode2IdxKey key = (SecureBuffISOLangByCode2IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode2IdxKey();

		key.setOptionalISO6391Code( ISO6391Code );
		ISecureISOLang[] recArray;
		if( dictByCode2Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, SecureBuffISOLang > subdictCode2Idx
				= dictByCode2Idx.get( key );
			recArray = new ISecureISOLang[ subdictCode2Idx.size() ];
			Iterator< SecureBuffISOLang > iter = subdictCode2Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, SecureBuffISOLang > subdictCode2Idx
				= new HashMap< $implCommaIJavaOptAtomType$, SecureBuffISOLang >();
			dictByCode2Idx.put( key, subdictCode2Idx );
			recArray = new ISecureISOLang[0];
		}
		return( recArray );
	}

	@Override
	public ISecureISOLang readDerivedByIdIdx( ISecureAuthorization Authorization,
		short ISOLangId )
	{
		final String S_ProcName = "SecureRamISOLang.readDerivedByIdIdx() ";
		ISecureISOLang buff;
		if( dictByPKey.containsKey( ISOLangId ) ) {
			buff = dictByPKey.get( ISOLangId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOLang readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamISOLang.readRec";
		ISecureISOLang buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureISOLang.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOLang lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureISOLang buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureISOLang.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOLang[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamISOLang.readAllRec";
		ISecureISOLang buff;
		ArrayList<ISecureISOLang> filteredList = new ArrayList<ISecureISOLang>();
		ISecureISOLang[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureISOLang.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureISOLang[0] ) );
	}

	@Override
	public ISecureISOLang readRecByIdIdx( ISecureAuthorization Authorization,
		short ISOLangId )
	{
		final String S_ProcName = "SecureRamISOLang.readRecByIdIdx() ";
		ISecureISOLang buff = readDerivedByIdIdx( Authorization,
			ISOLangId );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureISOLang.CLASS_CODE ) ) {
			return( (ISecureISOLang)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureISOLang readRecByCode3Idx( ISecureAuthorization Authorization,
		String ISO6392Code )
	{
		final String S_ProcName = "SecureRamISOLang.readRecByCode3Idx() ";
		ISecureISOLang buff = readDerivedByCode3Idx( Authorization,
			ISO6392Code );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureISOLang.CLASS_CODE ) ) {
			return( (ISecureISOLang)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureISOLang[] readRecByCode2Idx( ISecureAuthorization Authorization,
		String ISO6391Code )
	{
		final String S_ProcName = "SecureRamISOLang.readRecByCode2Idx() ";
		ISecureISOLang buff;
		ArrayList<ISecureISOLang> filteredList = new ArrayList<ISecureISOLang>();
		ISecureISOLang[] buffList = readDerivedByCode2Idx( Authorization,
			ISO6391Code );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureISOLang.CLASS_CODE ) ) {
				filteredList.add( (ISecureISOLang)buff );
			}
		}
		return( filteredList.toArray( new ISecureISOLang[0] ) );
	}

	public ISecureISOLang updateISOLang( ISecureAuthorization Authorization,
		ISecureISOLang iBuff )
	{
		SecureBuffISOLang Buff = (SecureBuffISOLang)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		SecureBuffISOLang existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateISOLang",
				"Existing record not found",
				"Existing record not found",
				"ISOLang",
				"ISOLang",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateISOLang",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffISOLangByCode3IdxKey existingKeyCode3Idx = (SecureBuffISOLangByCode3IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode3IdxKey();
		existingKeyCode3Idx.setRequiredISO6392Code( existing.getRequiredISO6392Code() );

		SecureBuffISOLangByCode3IdxKey newKeyCode3Idx = (SecureBuffISOLangByCode3IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode3IdxKey();
		newKeyCode3Idx.setRequiredISO6392Code( Buff.getRequiredISO6392Code() );

		SecureBuffISOLangByCode2IdxKey existingKeyCode2Idx = (SecureBuffISOLangByCode2IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode2IdxKey();
		existingKeyCode2Idx.setOptionalISO6391Code( existing.getOptionalISO6391Code() );

		SecureBuffISOLangByCode2IdxKey newKeyCode2Idx = (SecureBuffISOLangByCode2IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode2IdxKey();
		newKeyCode2Idx.setOptionalISO6391Code( Buff.getOptionalISO6391Code() );

		// Check unique indexes

		if( ! existingKeyCode3Idx.equals( newKeyCode3Idx ) ) {
			if( dictByCode3Idx.containsKey( newKeyCode3Idx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateISOLang",
					"ISOLang6392Idx",
					"ISOLang6392Idx",
					newKeyCode3Idx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, SecureBuffISOLang > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByCode3Idx.remove( existingKeyCode3Idx );
		dictByCode3Idx.put( newKeyCode3Idx, Buff );

		subdict = dictByCode2Idx.get( existingKeyCode2Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByCode2Idx.containsKey( newKeyCode2Idx ) ) {
			subdict = dictByCode2Idx.get( newKeyCode2Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffISOLang >();
			dictByCode2Idx.put( newKeyCode2Idx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteISOLang( ISecureAuthorization Authorization,
		ISecureISOLang iBuff )
	{
		final String S_ProcName = "SecureRamISOLangTable.deleteISOLang() ";
		SecureBuffISOLang Buff = (SecureBuffISOLang)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		SecureBuffISOLang existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteISOLang",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckISOLangCountries[] = schema.getTableISOCtryLang().readDerivedByLangIdx( Authorization,
						existing.getRequiredISOLangId() );
		if( arrCheckISOLangCountries.length > 0 ) {
			schema.getTableISOCtryLang().deleteISOCtryLangByLangIdx( Authorization,
						existing.getRequiredISOLangId() );
		}
		SecureBuffISOLangByCode3IdxKey keyCode3Idx = (SecureBuffISOLangByCode3IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode3IdxKey();
		keyCode3Idx.setRequiredISO6392Code( existing.getRequiredISO6392Code() );

		SecureBuffISOLangByCode2IdxKey keyCode2Idx = (SecureBuffISOLangByCode2IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode2IdxKey();
		keyCode2Idx.setOptionalISO6391Code( existing.getOptionalISO6391Code() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, SecureBuffISOLang > subdict;

		dictByPKey.remove( pkey );

		dictByCode3Idx.remove( keyCode3Idx );

		subdict = dictByCode2Idx.get( keyCode2Idx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteISOLangByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffISOLang cur;
		LinkedList<SecureBuffISOLang> matchSet = new LinkedList<SecureBuffISOLang>();
		Iterator<SecureBuffISOLang> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffISOLang> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffISOLang)(schema.getTableISOLang().readDerivedByIdIdx( Authorization,
				cur.getRequiredISOLangId() ));
			deleteISOLang( Authorization, cur );
		}
	}

	@Override
	public void deleteISOLangByCode3Idx( ISecureAuthorization Authorization,
		String argISO6392Code )
	{
		SecureBuffISOLangByCode3IdxKey key = (SecureBuffISOLangByCode3IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode3IdxKey();
		key.setRequiredISO6392Code( argISO6392Code );
		deleteISOLangByCode3Idx( Authorization, key );
	}

	@Override
	public void deleteISOLangByCode3Idx( ISecureAuthorization Authorization,
		ISecureISOLangByCode3IdxKey argKey )
	{
		SecureBuffISOLang cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffISOLang> matchSet = new LinkedList<SecureBuffISOLang>();
		Iterator<SecureBuffISOLang> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffISOLang> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffISOLang)(schema.getTableISOLang().readDerivedByIdIdx( Authorization,
				cur.getRequiredISOLangId() ));
			deleteISOLang( Authorization, cur );
		}
	}

	@Override
	public void deleteISOLangByCode2Idx( ISecureAuthorization Authorization,
		String argISO6391Code )
	{
		SecureBuffISOLangByCode2IdxKey key = (SecureBuffISOLangByCode2IdxKey)schema.getSecureBuffFactory().getFactoryISOLang().newByCode2IdxKey();
		key.setOptionalISO6391Code( argISO6391Code );
		deleteISOLangByCode2Idx( Authorization, key );
	}

	@Override
	public void deleteISOLangByCode2Idx( ISecureAuthorization Authorization,
		ISecureISOLangByCode2IdxKey argKey )
	{
		SecureBuffISOLang cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalISO6391Code() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffISOLang> matchSet = new LinkedList<SecureBuffISOLang>();
		Iterator<SecureBuffISOLang> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffISOLang> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffISOLang)(schema.getTableISOLang().readDerivedByIdIdx( Authorization,
				cur.getRequiredISOLangId() ));
			deleteISOLang( Authorization, cur );
		}
	}
}
