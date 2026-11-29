
// Description: Java 25 in-memory RAM DbIO implementation for URLProtocol.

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

package server.markhome.giai.v1_1.internet.internetram;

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
 *	InterNetRamURLProtocolTable in-memory RAM DbIO implementation
 *	for URLProtocol.
 */
public class InterNetRamURLProtocolTable
	implements IInterNetURLProtocolTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffURLProtocol > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffURLProtocol >();
	private Map< InterNetBuffURLProtocolByUNameIdxKey,
			InterNetBuffURLProtocol > dictByUNameIdx
		= new HashMap< InterNetBuffURLProtocolByUNameIdxKey,
			InterNetBuffURLProtocol >();
	private Map< InterNetBuffURLProtocolByIsSecureIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffURLProtocol >> dictByIsSecureIdx
		= new HashMap< InterNetBuffURLProtocolByIsSecureIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffURLProtocol >>();

	public InterNetRamURLProtocolTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffURLProtocol ensureRec(IInterNetURLProtocol rec) {
		return (((InterNetBuffURLProtocolFactoryService)(schema.getInterNetBuffFactory().getFactoryURLProtocol())).ensureRec(rec));
	}

	@Override
	public IInterNetURLProtocol createURLProtocol( ISecureAuthorization Authorization,
		IInterNetURLProtocol iBuff )
	{
		final String S_ProcName = "createURLProtocol";
		
		InterNetBuffURLProtocol Buff = (InterNetBuffURLProtocol)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextURLProtocolIdGen();
		Buff.setRequiredURLProtocolId( pkey );
		InterNetBuffURLProtocolByUNameIdxKey keyUNameIdx = (InterNetBuffURLProtocolByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		InterNetBuffURLProtocolByIsSecureIdxKey keyIsSecureIdx = (InterNetBuffURLProtocolByIsSecureIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		keyIsSecureIdx.setRequiredIsSecure( Buff.getRequiredIsSecure() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"URLProtocolUNameIdx",
				"URLProtocolUNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffURLProtocol > subdictIsSecureIdx;
		if( dictByIsSecureIdx.containsKey( keyIsSecureIdx ) ) {
			subdictIsSecureIdx = dictByIsSecureIdx.get( keyIsSecureIdx );
		}
		else {
			subdictIsSecureIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffURLProtocol >();
			dictByIsSecureIdx.put( keyIsSecureIdx, subdictIsSecureIdx );
		}
		subdictIsSecureIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetURLProtocol.CLASS_CODE) {
				InterNetBuffURLProtocol retbuff = ((InterNetBuffURLProtocol)(schema.getInterNetBuffFactory().getFactoryURLProtocol().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetURLProtocol readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readDerived";
		IInterNetURLProtocol buff;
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
	public IInterNetURLProtocol lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamURLProtocol.lockDerived";
		IInterNetURLProtocol buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetURLProtocol[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamURLProtocol.readAllDerived";
		IInterNetURLProtocol[] retList = new IInterNetURLProtocol[ dictByPKey.values().size() ];
		Iterator< InterNetBuffURLProtocol > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetURLProtocol readDerivedByUNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readDerivedByUNameIdx";
		InterNetBuffURLProtocolByUNameIdxKey key = (InterNetBuffURLProtocolByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByUNameIdxKey();

		key.setRequiredName( Name );
		IInterNetURLProtocol buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetURLProtocol[] readDerivedByIsSecureIdx( ISecureAuthorization Authorization,
		boolean IsSecure )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readDerivedByIsSecureIdx";
		InterNetBuffURLProtocolByIsSecureIdxKey key = (InterNetBuffURLProtocolByIsSecureIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByIsSecureIdxKey();

		key.setRequiredIsSecure( IsSecure );
		IInterNetURLProtocol[] recArray;
		if( dictByIsSecureIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffURLProtocol > subdictIsSecureIdx
				= dictByIsSecureIdx.get( key );
			recArray = new IInterNetURLProtocol[ subdictIsSecureIdx.size() ];
			Iterator< InterNetBuffURLProtocol > iter = subdictIsSecureIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffURLProtocol > subdictIsSecureIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffURLProtocol >();
			dictByIsSecureIdx.put( key, subdictIsSecureIdx );
			recArray = new IInterNetURLProtocol[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetURLProtocol readDerivedByIdIdx( ISecureAuthorization Authorization,
		int URLProtocolId )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readDerivedByIdIdx() ";
		IInterNetURLProtocol buff;
		if( dictByPKey.containsKey( URLProtocolId ) ) {
			buff = dictByPKey.get( URLProtocolId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetURLProtocol readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readRec";
		IInterNetURLProtocol buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetURLProtocol.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetURLProtocol lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetURLProtocol buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetURLProtocol.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetURLProtocol[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readAllRec";
		IInterNetURLProtocol buff;
		ArrayList<IInterNetURLProtocol> filteredList = new ArrayList<IInterNetURLProtocol>();
		IInterNetURLProtocol[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetURLProtocol.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetURLProtocol[0] ) );
	}

	@Override
	public IInterNetURLProtocol readRecByIdIdx( ISecureAuthorization Authorization,
		int URLProtocolId )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readRecByIdIdx() ";
		IInterNetURLProtocol buff = readDerivedByIdIdx( Authorization,
			URLProtocolId );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetURLProtocol.CLASS_CODE ) ) {
			return( (IInterNetURLProtocol)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetURLProtocol readRecByUNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readRecByUNameIdx() ";
		IInterNetURLProtocol buff = readDerivedByUNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetURLProtocol.CLASS_CODE ) ) {
			return( (IInterNetURLProtocol)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetURLProtocol[] readRecByIsSecureIdx( ISecureAuthorization Authorization,
		boolean IsSecure )
	{
		final String S_ProcName = "InterNetRamURLProtocol.readRecByIsSecureIdx() ";
		IInterNetURLProtocol buff;
		ArrayList<IInterNetURLProtocol> filteredList = new ArrayList<IInterNetURLProtocol>();
		IInterNetURLProtocol[] buffList = readDerivedByIsSecureIdx( Authorization,
			IsSecure );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetURLProtocol.CLASS_CODE ) ) {
				filteredList.add( (IInterNetURLProtocol)buff );
			}
		}
		return( filteredList.toArray( new IInterNetURLProtocol[0] ) );
	}

	public IInterNetURLProtocol updateURLProtocol( ISecureAuthorization Authorization,
		IInterNetURLProtocol iBuff )
	{
		InterNetBuffURLProtocol Buff = (InterNetBuffURLProtocol)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffURLProtocol existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateURLProtocol",
				"Existing record not found",
				"Existing record not found",
				"URLProtocol",
				"URLProtocol",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateURLProtocol",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffURLProtocolByUNameIdxKey existingKeyUNameIdx = (InterNetBuffURLProtocolByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffURLProtocolByUNameIdxKey newKeyUNameIdx = (InterNetBuffURLProtocolByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		InterNetBuffURLProtocolByIsSecureIdxKey existingKeyIsSecureIdx = (InterNetBuffURLProtocolByIsSecureIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		existingKeyIsSecureIdx.setRequiredIsSecure( existing.getRequiredIsSecure() );

		InterNetBuffURLProtocolByIsSecureIdxKey newKeyIsSecureIdx = (InterNetBuffURLProtocolByIsSecureIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		newKeyIsSecureIdx.setRequiredIsSecure( Buff.getRequiredIsSecure() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateURLProtocol",
					"URLProtocolUNameIdx",
					"URLProtocolUNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffURLProtocol > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		subdict = dictByIsSecureIdx.get( existingKeyIsSecureIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByIsSecureIdx.containsKey( newKeyIsSecureIdx ) ) {
			subdict = dictByIsSecureIdx.get( newKeyIsSecureIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffURLProtocol >();
			dictByIsSecureIdx.put( newKeyIsSecureIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteURLProtocol( ISecureAuthorization Authorization,
		IInterNetURLProtocol iBuff )
	{
		final String S_ProcName = "InterNetRamURLProtocolTable.deleteURLProtocol() ";
		InterNetBuffURLProtocol Buff = (InterNetBuffURLProtocol)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffURLProtocol existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteURLProtocol",
				pkey );
		}
		InterNetBuffURLProtocolByUNameIdxKey keyUNameIdx = (InterNetBuffURLProtocolByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffURLProtocolByIsSecureIdxKey keyIsSecureIdx = (InterNetBuffURLProtocolByIsSecureIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		keyIsSecureIdx.setRequiredIsSecure( existing.getRequiredIsSecure() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffURLProtocol > subdict;

		dictByPKey.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		subdict = dictByIsSecureIdx.get( keyIsSecureIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteURLProtocolByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffURLProtocol cur;
		LinkedList<InterNetBuffURLProtocol> matchSet = new LinkedList<InterNetBuffURLProtocol>();
		Iterator<InterNetBuffURLProtocol> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffURLProtocol> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffURLProtocol)(schema.getTableURLProtocol().readDerivedByIdIdx( Authorization,
				cur.getRequiredURLProtocolId() ));
			deleteURLProtocol( Authorization, cur );
		}
	}

	@Override
	public void deleteURLProtocolByUNameIdx( ISecureAuthorization Authorization,
		String argName )
	{
		InterNetBuffURLProtocolByUNameIdxKey key = (InterNetBuffURLProtocolByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByUNameIdxKey();
		key.setRequiredName( argName );
		deleteURLProtocolByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteURLProtocolByUNameIdx( ISecureAuthorization Authorization,
		IInterNetURLProtocolByUNameIdxKey argKey )
	{
		InterNetBuffURLProtocol cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffURLProtocol> matchSet = new LinkedList<InterNetBuffURLProtocol>();
		Iterator<InterNetBuffURLProtocol> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffURLProtocol> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffURLProtocol)(schema.getTableURLProtocol().readDerivedByIdIdx( Authorization,
				cur.getRequiredURLProtocolId() ));
			deleteURLProtocol( Authorization, cur );
		}
	}

	@Override
	public void deleteURLProtocolByIsSecureIdx( ISecureAuthorization Authorization,
		boolean argIsSecure )
	{
		InterNetBuffURLProtocolByIsSecureIdxKey key = (InterNetBuffURLProtocolByIsSecureIdxKey)schema.getInterNetBuffFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		key.setRequiredIsSecure( argIsSecure );
		deleteURLProtocolByIsSecureIdx( Authorization, key );
	}

	@Override
	public void deleteURLProtocolByIsSecureIdx( ISecureAuthorization Authorization,
		IInterNetURLProtocolByIsSecureIdxKey argKey )
	{
		InterNetBuffURLProtocol cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffURLProtocol> matchSet = new LinkedList<InterNetBuffURLProtocol>();
		Iterator<InterNetBuffURLProtocol> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffURLProtocol> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffURLProtocol)(schema.getTableURLProtocol().readDerivedByIdIdx( Authorization,
				cur.getRequiredURLProtocolId() ));
			deleteURLProtocol( Authorization, cur );
		}
	}
}
